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
	public PuntuacionEmociones getPuntuacinesEmocionesPorId(int id) {
		return puntuacionEmocionesRepositorio.findById(id).orElse(null);
	}

	@Override
	public PuntuacionEmociones savePuntuacionEmociones(PuntuacionEmociones puntuacionEmociones) {
		return puntuacionEmocionesRepositorio.save(puntuacionEmociones);
	}

	@Override
	public void deletePuntuacionEmociones(int id) {
		puntuacionEmocionesRepositorio.deleteById(id);
	}

	public List<PuntuacionEmociones> findByCandidato(Candidato candidato){
		return puntuacionEmocionesRepositorio.findByCandidato(candidato);

	}
	public List<PuntuacionEmociones> findByCandidato_Id(Integer idCandidato){
		return puntuacionEmocionesRepositorio.findByCandidato_Id(idCandidato);
	}

	public void saveCandidatoAndPuntuacion (List<EmocionHelper> listaEmociones, String file_id, Boolean reproceso, Candidato candidato, PuntuacionEmociones puntuacionEmociones, int id_cargo){

		String nombreVideo = "";
		entrevista = new Entrevista();
		String regex = ".*?_.*?_(\\d{4}-\\d{2}-\\d{2})\\..*";
		Pattern pattern = Pattern.compile(regex);

		for (int i = 0; i < listaEmociones.size(); i++) {
			if (!reproceso) {
				candidato = new Candidato();
				puntuacionEmociones = new PuntuacionEmociones();
			}
			nombreVideo = listaEmociones.get(i).getNombre_video();
			candidato.setPrimerNombreApellidoFromVideoname(nombreVideo);
			candidato.setFechaRegistro(LocalDate.now());

			double puntuacion = 0.00000;

			for (int j = 0; j < listaEmociones.get(i).getEmocions().size(); j++) {
				switch (listaEmociones.get(i).getEmocions().get(j).getEmotion().toUpperCase()) {
					case  "NEUTRO":
						puntuacion = 100*listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_neutro(puntuacion);
						break;
					case "FELICIDAD":
						puntuacion = 100*listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_felicidad(puntuacion);
						break;
					case "TRISTEZA" :
						puntuacion = 100*listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_tristeza(puntuacion);
						break;
					case "ENOJO":
						puntuacion = 100*listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_enojo(puntuacion);
						break;
					case "MIEDO":
						puntuacion = 100*listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_miedo(puntuacion);
						break;
					case "DESAGRADO" :
						puntuacion = 100*listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_desagrado(puntuacion);
						break;
					case "SORPRESA":
						puntuacion = 100*listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_sorpresa(puntuacion);
						break;
				}
			}

			puntuacionEmociones.setCandidato(candidato);

			if (reproceso){
				//ToDo se debe actualizar la tabla candidatoy puntuación de emociones
			}else{
				this.candidatoServicio.saveCandidato(candidato);
				savePuntuacionEmociones(puntuacionEmociones);
				entrevista.setCandidato(candidato);
				Matcher matcher = pattern.matcher(nombreVideo);

				if (matcher.find()) {
					String fecha = matcher.group(1);
					entrevista.setFecha(LocalDate.parse(fecha));
				}
				entrevista.setUrlGrabacion("http://localhost:8000/analyze-drive?file_id=" + file_id);
				entrevista.setEstado("Procesado");
				entrevista.setFechaRegistro(LocalDate.now());
				entrevistaServicio.saveEntrevista(entrevista);
				sesionAnalisisFacial = new SesionAnalisisFacial();
				sesionAnalisisFacial.setEntrevista(entrevista);
				sesionAnalisisFacial.setModeloIA_version("face_landmarker_v2_with_blendshapes");

				sesionAnalisisFacialServicio.saveSesionAnalisisFacial(sesionAnalisisFacial);

				cargo = cargoServicio.getCargoPorId(id_cargo);
				cargoEntrevista.setCargo(cargo);
				cargoEntrevista.setEntrevista(entrevista);
				


			}
			nombreVideo = "";
		}

	}
}
