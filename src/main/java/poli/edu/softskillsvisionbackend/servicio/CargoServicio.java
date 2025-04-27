package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Cargo;
import poli.edu.softskillsvisionbackend.modelo.PuntuacionEmociones;
import poli.edu.softskillsvisionbackend.repositorio.CargoRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.ICargoServicio;

import java.util.List;

@Service
public class CargoServicio implements ICargoServicio {

	@Autowired
	CargoRepositorio cargoRepositorio;

	@Override
	public List<Cargo> listar() {
		return cargoRepositorio.findAll();
	}

	@Override
	public Cargo getCargoPorId(int id_cargo) {
		return cargoRepositorio.findById(id_cargo).orElse(null);
	}

	@Override
	public Cargo saveCargoServicio(Cargo cargo) {
		return cargoRepositorio.save(cargo);
	}

	@Override
	public void deleteCargo(int id_cargo) {
		cargoRepositorio.deleteById(id_cargo);
	}

	public Page<Cargo> listar(Pageable pageable){

		Page<Cargo> listPageCargo = cargoRepositorio.findAll(pageable).map(cargo -> new Cargo(cargo));
		return listPageCargo;
	}
}
