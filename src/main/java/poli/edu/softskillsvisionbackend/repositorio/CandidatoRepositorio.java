package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Candidato;

public interface CandidatoRepositorio extends JpaRepository<Candidato, Integer> {
}
