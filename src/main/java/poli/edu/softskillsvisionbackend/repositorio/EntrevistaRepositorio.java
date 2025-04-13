package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.modelo.Entrevista;


import java.util.List;

public interface EntrevistaRepositorio extends JpaRepository<Entrevista, Integer> {
	List<Candidato> findByCandidato(Candidato candidato);

	List<Candidato> findByCandidato_Id(Integer idCandidato);
}
