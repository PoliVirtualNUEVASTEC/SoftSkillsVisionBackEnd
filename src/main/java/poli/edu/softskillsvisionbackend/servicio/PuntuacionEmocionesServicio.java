package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.modelo.PuntuacionEmociones;
import poli.edu.softskillsvisionbackend.repositorio.PuntuacionEmocionesRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IPuntuacionEmocionesServicio;

import java.util.List;

@Service
public class PuntuacionEmocionesServicio implements IPuntuacionEmocionesServicio {

	@Autowired
	PuntuacionEmocionesRepositorio puntuacionEmocionesRepositorio;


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
}
