package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Cargo;
import poli.edu.softskillsvisionbackend.modelo.CargoEntrevista;
import poli.edu.softskillsvisionbackend.modelo.CargoHabilidadesRequerida;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;

import java.util.List;

public interface CargoEntrevistaRepositorio extends JpaRepository<CargoEntrevista, Integer> {
	List<CargoHabilidadesRequerida> findByCargo(Cargo cargo);
	//List<CargoHabilidadesRequerida> findByCargo_Id(Integer idCargo);
	List<CargoHabilidadesRequerida> findByHabilidadesBlandas(HabilidadesBlandas habilidad);
}
