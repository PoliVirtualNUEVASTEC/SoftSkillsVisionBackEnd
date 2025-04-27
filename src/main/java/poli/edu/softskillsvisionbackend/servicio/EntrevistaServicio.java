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
	public Entrevista getEntrevistaPorId(int id_entrevista) {
		return entrevistaRepositorio.findById(id_entrevista).orElse(null);
	}

	@Override
	public Entrevista saveEntrevista(Entrevista entrevista) {
		return entrevistaRepositorio.save(entrevista);
	}

	@Override
	public void deleteEntrevista(int id_entrevista) {
		entrevistaRepositorio.deleteById(id_entrevista);
	}

	public Entrevista findByCandidato(Candidato candidato){
		return entrevistaRepositorio.findByCandidato(candidato);
	}

	public Entrevista findByUrlGrabacion(String file_id){
		return entrevistaRepositorio.findByUrlGrabacion(file_id);
	}


}
