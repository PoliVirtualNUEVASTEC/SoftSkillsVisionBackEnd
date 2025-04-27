package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.modelo.PuntuacionEmociones;

import java.util.List;

public interface PuntuacionEmocionesRepositorio extends JpaRepository<PuntuacionEmociones, Integer> {
	PuntuacionEmociones findByCandidato(Candidato candidato);

}
