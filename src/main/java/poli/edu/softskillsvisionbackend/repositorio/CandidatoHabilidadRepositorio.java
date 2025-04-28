package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidad;
import poli.edu.softskillsvisionbackend.modelo.Entrevista;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;

import java.util.List;

public interface CandidatoHabilidadRepositorio extends JpaRepository<CandidatoHabilidad, Integer> {

	List<CandidatoHabilidad> findAllByCandidatoOrderByCandidatoAsc(Candidato candidato);

	CandidatoHabilidad findAllByHabilidad(HabilidadesBlandas habilidad);

}
