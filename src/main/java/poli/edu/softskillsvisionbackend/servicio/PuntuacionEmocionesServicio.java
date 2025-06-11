package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.*;
import poli.edu.softskillsvisionbackend.repositorio.PuntuacionEmocionesRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IPuntuacionEmocionesServicio;

import java.time.LocalDate;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class PuntuacionEmocionesServicio implements IPuntuacionEmocionesServicio {

	@Autowired
	PuntuacionEmocionesRepositorio puntuacionEmocionesRepositorio;

	private Candidato candidato;
	private PuntuacionEmociones puntuacionEmociones;
	private Entrevista entrevista;
	private SesionAnalisisFacial sesionAnalisisFacial;
	private CargoEntrevista cargoEntrevista;
	private Cargo cargo = new Cargo();

	@Autowired
	private CandidatoServicio candidatoServicio;
	@Autowired
	private EmocionServicio emocionServicio;
	@Autowired
	private EntrevistaServicio entrevistaServicio;
	@Autowired
	private SesionAnalisisFacialServicio sesionAnalisisFacialServicio;
	@Autowired
	private  CargoEntrevistaServicio cargoEntrevistaServicio;
	@Autowired
	private CargoServicio cargoServicio;


	@Override
	public List<PuntuacionEmociones> listar() {
		return puntuacionEmocionesRepositorio.findAll();
	}

	@Override
	public PuntuacionEmociones getPuntuacinesEmocionesPorId(int id_puntuacion_emociones) {
		return puntuacionEmocionesRepositorio.findById(id_puntuacion_emociones).orElse(null);
	}

	@Override
	public PuntuacionEmociones savePuntuacionEmociones(PuntuacionEmociones puntuacionEmociones) {
		return puntuacionEmocionesRepositorio.save(puntuacionEmociones);
	}

	@Override
	public void deletePuntuacionEmociones(int id_puntuacion_emociones) {
		puntuacionEmocionesRepositorio.deleteById(id_puntuacion_emociones);
	}

	public PuntuacionEmociones findByCandidato(Candidato candidato){
		return puntuacionEmocionesRepositorio.findByCandidato(candidato);

	}

	//saveCandidatoAndPuntuación: Se encarga de recibir la lista de emociones detectada en python y almacenar la información
	public void saveCandidatoAndPuntuacion (List<EmocionHelper> listaEmocionesHelper, String file_id){
		Boolean reproceso = false;
		Candidato candidato = new Candidato();
		PuntuacionEmociones puntuacionEmociones = new PuntuacionEmociones();

		String nombreVideo = "";

		String regex = ".*?_.*?_(\\d{4}-\\d{2}-\\d{2})\\..*";
		Pattern pattern = Pattern.compile(regex);
		//cargo = cargoServicio.getCargoPorId(id_cargo);
		int idsesionAnalisisFacial = -1;


		for (int i = 0; i < listaEmocionesHelper.size(); i++) {

			this.entrevista = new Entrevista();
			this.cargoEntrevista = new CargoEntrevista();
			Entrevista entrevista1 = new Entrevista();

			//Consulta si existe entrevista para el candidato, si existe se actuliza la información que hay del candidato
			entrevista1 = this.entrevistaServicio.findByUrlGrabacion(listaEmocionesHelper.get(i).getId_video());
			if (entrevista1 != null) {
				reproceso = true;
			}
			candidato = new Candidato();
			puntuacionEmociones = new PuntuacionEmociones();
			if (reproceso) {
				candidato = entrevista1.getCandidato();
				this.entrevista = entrevista1;
				puntuacionEmociones = puntuacionEmocionesRepositorio.findByCandidato(candidato);
				this.sesionAnalisisFacial = this.sesionAnalisisFacialServicio.findByEntrevista(entrevista1);
				idsesionAnalisisFacial = this.sesionAnalisisFacial.getId_sesion_analisis_facial();
				if (cargo != null) {
					this.cargoEntrevista = cargoEntrevistaServicio.findByEntrevista(entrevista1);
				}
			}

			nombreVideo = listaEmocionesHelper.get(i).getNombre_video();
			candidato.setPrimerNombreApellidoFromVideoname(nombreVideo);
			candidato.setFechaRegistro(LocalDate.now());

			double puntuacion = 0.00000;

			for (int j = 0; j < listaEmocionesHelper.get(i).getEmocions().size(); j++) {
				switch (listaEmocionesHelper.get(i).getEmocions().get(j).getEmotion().toUpperCase()) {
					case  "NEUTRO":
						puntuacion = 10*listaEmocionesHelper.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_neutro(puntuacion);
						break;
					case "FELICIDAD":
						puntuacion = 10*listaEmocionesHelper.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_felicidad(puntuacion);
						break;
					case "TRISTEZA" :
						puntuacion = 10*listaEmocionesHelper.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_tristeza(puntuacion);
						break;
					case "ENOJO":
						puntuacion = 10*listaEmocionesHelper.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_enojo(puntuacion);
						break;
					case "MIEDO":
						puntuacion = 10*listaEmocionesHelper.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_miedo(puntuacion);
						break;
					case "DESAGRADO" :
						puntuacion = 10*listaEmocionesHelper.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_desagrado(puntuacion);
						break;
					case "SORPRESA":
						puntuacion = 10*listaEmocionesHelper.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_sorpresa(puntuacion);
						break;
				}
			}

			puntuacionEmociones.setCandidato(candidato);


				this.candidatoServicio.saveCandidato(candidato); //Almacenando candidato

				savePuntuacionEmociones(puntuacionEmociones); //Almacenando el puntaje obtenido por el candidato

				Matcher matcher = pattern.matcher(nombreVideo);
				if (matcher.find()) {
					String fecha = matcher.group(1);
					entrevista.setFecha(LocalDate.parse(fecha));
				}

				entrevista.setCandidato(candidato);
				entrevista.setUrlGrabacion(listaEmocionesHelper.get(i).getId_video()); //Almacena id especifico del video
				entrevista.setEstado("Procesado");
				entrevista.setFechaRegistro(LocalDate.now());
				entrevistaServicio.saveEntrevista(entrevista); //Almacenando entrevista

				sesionAnalisisFacial = new SesionAnalisisFacial();
				if (idsesionAnalisisFacial != -1) {
					this.sesionAnalisisFacial.setId_sesion_analisis_facial(idsesionAnalisisFacial);
				}
				sesionAnalisisFacial.setEntrevista(entrevista);
				sesionAnalisisFacial.setFechaInicioAnalisis(LocalDate.now());
				sesionAnalisisFacial.setFechaFinAnalisis(LocalDate.now());
				sesionAnalisisFacial.setEstado("Anális completado");
				sesionAnalisisFacial.setModeloIA_version("face_landmarker_v2_with_blendshapes");
				sesionAnalisisFacialServicio.saveSesionAnalisisFacial(sesionAnalisisFacial);//Almacenando sesion facial

				//Almacenando los id de cargo y entrevista relacionado, si cargo existe
				/**if (cargo != null) {
					cargo.setId_cargo(id_cargo);
					cargoEntrevista.setCargo(cargo);
					cargoEntrevista.setEntrevista(entrevista);
				}**/

			nombreVideo = "";
		}

	}
}
