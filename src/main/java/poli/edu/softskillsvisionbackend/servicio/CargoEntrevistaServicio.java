package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.*;
import poli.edu.softskillsvisionbackend.repositorio.CargoEntrevistaRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.ICargoEntrevistaServicio;

import java.util.List;

@Service
public class CargoEntrevistaServicio implements ICargoEntrevistaServicio {

	@Autowired
	private CargoEntrevistaRepositorio cargoEntrevistaRepositorio;

	@Override
	public List<CargoEntrevista> listar() {
		return cargoEntrevistaRepositorio.findAll();
	}

	@Override
	public CargoEntrevista getCargoEntrevistaPorId(int id_cargo_entrevista) {
		return cargoEntrevistaRepositorio.findById(id_cargo_entrevista).orElse(null);
	}

	@Override
	public CargoEntrevista saveCargoEntrevista(CargoEntrevista cargoEntrevista) {
		return cargoEntrevistaRepositorio.save(cargoEntrevista);
	}

	@Override
	public void deleteCargoEntrevista(int id_cargo_entrevista) {
		cargoEntrevistaRepositorio.deleteById(id_cargo_entrevista);
	}

	public CargoEntrevista findByCargo(Cargo cargo) {
		return cargoEntrevistaRepositorio.findByCargo(cargo);
	}

	public CargoEntrevista findByEntrevista(Entrevista entrevista) {
		return cargoEntrevistaRepositorio.findByEntrevista(entrevista);
	}

}
