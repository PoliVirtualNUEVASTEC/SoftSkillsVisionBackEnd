package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Cargo;
import poli.edu.softskillsvisionbackend.modelo.CargoHabilidadesRequerida;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;

import java.util.List;

public interface CargoHabilidadesRequeridaRepositorio extends JpaRepository<CargoHabilidadesRequerida, Integer> {
	// Buscar por objeto Cargo
	List<CargoHabilidadesRequerida> findByCargo(Cargo cargo);

	// Buscar por objeto Habilidad
	List<CargoHabilidadesRequerida> findByHabilidadesBlandas(HabilidadesBlandas habilidad);

}
