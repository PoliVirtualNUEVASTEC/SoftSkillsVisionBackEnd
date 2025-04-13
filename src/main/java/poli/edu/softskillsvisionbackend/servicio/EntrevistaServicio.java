package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Entrevista;
import poli.edu.softskillsvisionbackend.repositorio.EntrevistaRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IEntrevistaServicio;
import poli.edu.softskillsvisionbackend.modelo.Candidato;

import java.util.List;

@Service
public class EntrevistaServicio implements IEntrevistaServicio {

	@Autowired
	EntrevistaRepositorio entrevistaRepositorio;

	@Override
	public List<Entrevista> listar() {
		return entrevistaRepositorio.findAll();
	}

	@Override
	public Entrevista getEntrevistaPorId(int id) {
		return entrevistaRepositorio.findById(id).orElse(null);
	}

	@Override
	public Entrevista saveEntrevista(Entrevista entrevista) {
		return entrevistaRepositorio.save(entrevista);
	}

	@Override
	public void deleteEntrevista(int id) {
		entrevistaRepositorio.deleteById(id);
	}

	public List<Candidato> findByCandidato(Candidato candidato){
		return entrevistaRepositorio.findByCandidato(candidato);
	}
	public List<Candidato> findByCandidato_Id(Integer idCandidato){
		return entrevistaRepositorio.findByCandidato_Id(idCandidato);
	}

}
