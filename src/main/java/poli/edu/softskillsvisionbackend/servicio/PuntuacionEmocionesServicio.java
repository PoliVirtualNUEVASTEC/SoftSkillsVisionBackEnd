package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.modelo.EmocionHelper;
import poli.edu.softskillsvisionbackend.modelo.PuntuacionEmociones;
import poli.edu.softskillsvisionbackend.repositorio.PuntuacionEmocionesRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IPuntuacionEmocionesServicio;

import java.time.LocalDate;
import java.util.List;

@Service
public class PuntuacionEmocionesServicio implements IPuntuacionEmocionesServicio {

	@Autowired
	PuntuacionEmocionesRepositorio puntuacionEmocionesRepositorio;

	private Candidato candidato;
	private PuntuacionEmociones puntuacionEmociones;
	@Autowired
	private CandidatoServicio candidatoServicio;
	@Autowired
	private EmocionServicio emocionServicio;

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

	public void saveCandidatoAndPuntuacion (List<EmocionHelper> listaEmociones, String file_id, Boolean reproceso, Candidato candidato, PuntuacionEmociones puntuacionEmociones){

		String nombreVideo = "";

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
				switch (listaEmociones.get(i).getEmocions().get(j).getEmotion()) {
					case "Neutro" :
						puntuacion = listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_neutro(puntuacion);
						break;
					case "Feliz":
						puntuacion = listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_felicidad(puntuacion);
						break;
					case "Triste" :
						puntuacion = listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_tristeza(puntuacion);
						break;
					case "Enfadado":
						puntuacion = listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_enojo(puntuacion);
						break;
					case "Miedo":
						puntuacion = listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_miedo(puntuacion);
						break;
					case "Desagrado" :
						puntuacion = listaEmociones.get(i).getEmocions().get(j).getScore();
						puntuacionEmociones.setPuntuacion_desagrado(puntuacion);
						break;
					case "Sorpresa":
						puntuacion = listaEmociones.get(i).getEmocions().get(j).getScore();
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
			}
			nombreVideo = "";
		}

	}
}
