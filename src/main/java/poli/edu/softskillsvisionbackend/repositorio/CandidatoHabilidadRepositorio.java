package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidad;
import poli.edu.softskillsvisionbackend.modelo.Entrevista;

public interface CandidatoHabilidadRepositorio extends JpaRepository<CandidatoHabilidad, Integer> {

	CandidatoHabilidad findAllByCandidato(Candidato candidato);
	CandidatoHabilidad findAllByEntrevista(Entrevista entrevista);
}
