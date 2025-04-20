package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.*;

import java.util.List;

public interface CargoEntrevistaRepositorio extends JpaRepository<CargoEntrevista, Integer> {
	List<CargoEntrevista> findByCargo(Cargo cargo);

	List<CargoEntrevista> findByEntrevista(Entrevista entrevista);
}
