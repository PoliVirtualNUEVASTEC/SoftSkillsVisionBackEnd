package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.PuntuacionEmociones;

public interface PuntuacionEmocionesRepositorio extends JpaRepository<PuntuacionEmociones, Integer> {
}
