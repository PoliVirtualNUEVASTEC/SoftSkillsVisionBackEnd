package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.*;

import java.util.List;

public interface CargoEntrevistaRepositorio extends JpaRepository<CargoEntrevista, Integer> {
	CargoEntrevista findByCargo(Cargo cargo);

	CargoEntrevista findByEntrevista(Entrevista entrevista);
}
