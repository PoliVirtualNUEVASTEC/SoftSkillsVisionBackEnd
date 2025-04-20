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
	public CargoEntrevista getCargoEntrevistaPorId(int id) {
		return cargoEntrevistaRepositorio.findById(id).orElse(null);
	}

	@Override
	public CargoEntrevista saveCargoEntrevista(CargoEntrevista cargoEntrevista) {
		return cargoEntrevistaRepositorio.save(cargoEntrevista);
	}

	@Override
	public void deleteCargoEntrevista(int id) {
		cargoEntrevistaRepositorio.deleteById(id);
	}

	public List<CargoEntrevista> findByCargo(Cargo cargo) {
		return cargoEntrevistaRepositorio.findByCargo(cargo);
	}

	public List<CargoEntrevista> findByCargo_Id(Entrevista entrevista) {
		return cargoEntrevistaRepositorio.findByEntrevista(entrevista);

	}
}
