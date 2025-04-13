package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.repositorio.CandidatoRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.ICandidatoServicio;

import java.util.List;

@Service
public class CandidatoServicio implements ICandidatoServicio {

	@Autowired
	CandidatoRepositorio candidatoRepositorio;

	@Override
	public List<Candidato> listar() {
		return candidatoRepositorio.findAll();
	}

	@Override
	public Candidato getCandidatoPorId(int id) {
		return candidatoRepositorio.findById(id).orElse(null);
	}

	@Override
	public Candidato saveCandidadto(Candidato candidato) {
		return candidatoRepositorio.save(candidato);
	}

	@Override
	public void deleteCandidato(int id) {
		candidatoRepositorio.deleteById(id);
	}
}
