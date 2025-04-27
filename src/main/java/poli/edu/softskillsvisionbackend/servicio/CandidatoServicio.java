package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.modelo.PuntuacionEmociones;
import poli.edu.softskillsvisionbackend.repositorio.CandidatoRepositorio;
import poli.edu.softskillsvisionbackend.repositorio.PuntuacionEmocionesRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.ICandidatoServicio;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

@Service
public class CandidatoServicio implements ICandidatoServicio {

	@Autowired
	CandidatoRepositorio candidatoRepositorio;
	@Autowired
	PuntuacionEmocionesRepositorio puntuacionEmocionesRepositorio;


	@Override
	public List<Candidato> listar() {
		return candidatoRepositorio.findAll();
	}

	@Override
	public Candidato getCandidatoPorId(int id_candidato) {
		return candidatoRepositorio.findById(id_candidato).orElse(null);
	}

	@Override
	public Candidato saveCandidato(Candidato candidato) {

		return candidatoRepositorio.save(candidato);
	}

	@Override
	public void deleteCandidato(int id_candidato) {
		candidatoRepositorio.deleteById(id_candidato);
	}

	public Page<PuntuacionEmociones> listar(Pageable pageable){


		return puntuacionEmocionesRepositorio.findAll(pageable).map(puntuacionEmociones -> new PuntuacionEmociones(puntuacionEmociones));
	}
}
