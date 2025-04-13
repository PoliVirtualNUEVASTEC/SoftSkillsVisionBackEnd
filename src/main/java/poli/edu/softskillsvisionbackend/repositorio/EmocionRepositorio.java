package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Emocion;

public interface EmocionRepositorio extends JpaRepository<Emocion, Integer> {
}
