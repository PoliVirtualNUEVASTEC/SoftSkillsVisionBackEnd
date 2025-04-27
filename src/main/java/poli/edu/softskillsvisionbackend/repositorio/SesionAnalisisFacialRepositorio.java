package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Entrevista;
import poli.edu.softskillsvisionbackend.modelo.SesionAnalisisFacial;

import java.util.List;

public interface SesionAnalisisFacialRepositorio extends JpaRepository<SesionAnalisisFacial, Integer> {

	SesionAnalisisFacial findByEntrevista(Entrevista entrevista);
}
