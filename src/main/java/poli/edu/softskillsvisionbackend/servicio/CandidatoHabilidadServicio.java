package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidad;
import poli.edu.softskillsvisionbackend.repositorio.CandidatoHabilidadRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.ICandidatoHabilidadServicio;

import java.util.List;

@Service
public class CandidatoHabilidadServicio implements ICandidatoHabilidadServicio {

	@Autowired
	CandidatoHabilidadRepositorio candidatoHabilidadRepositorio;

	@Override
	public List<CandidatoHabilidad> listar() {
		return candidatoHabilidadRepositorio.findAll();
	}

	@Override
	public CandidatoHabilidad getCandidatoPorId(int id_candidato_habilidad) {
		return candidatoHabilidadRepositorio.findById(id_candidato_habilidad).orElse(null);
	}

	@Override
	public CandidatoHabilidad saveCandidatoHabilidad(CandidatoHabilidad candidatoHabilidad) {
		return candidatoHabilidadRepositorio.save(candidatoHabilidad);
	}

	@Override
	public void deleteCandidatoHabilidad(int id_candidato_habilidad) {
		candidatoHabilidadRepositorio.deleteById(id_candidato_habilidad);
	}

	public List<CandidatoHabilidad> listarOrdenIdCandidato() {
		Candidato candidato = new Candidato();
		var lista = candidatoHabilidadRepositorio.findAll();
		candidato = lista.get(0).getCandidato();
		return candidatoHabilidadRepositorio.findAllByCandidatoOrderByCandidatoAsc(candidato);
	}
}
