package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Cargo;

public interface CargoRepositorio extends JpaRepository<Cargo, Integer> {
}
