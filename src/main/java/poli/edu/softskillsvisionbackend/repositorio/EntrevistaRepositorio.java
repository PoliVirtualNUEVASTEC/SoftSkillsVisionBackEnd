package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Entrevista;

public interface EntrevistaRepositorio extends JpaRepository<Entrevista, Integer> {
}
