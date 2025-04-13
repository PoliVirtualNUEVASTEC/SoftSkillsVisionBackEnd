package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Cargo;
import poli.edu.softskillsvisionbackend.modelo.CargoHabilidadesRequerida;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;
import poli.edu.softskillsvisionbackend.repositorio.CargoHabilidadesRequeridaRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.ICargoHabilidadesRequeridaServicio;

import java.util.List;

@Service
public class CargoHabilidadesRequeridaServicio implements ICargoHabilidadesRequeridaServicio {

	@Autowired
	CargoHabilidadesRequeridaRepositorio cargoHabilidadesRequeridaRepositorio;


	@Override
	public List<CargoHabilidadesRequerida> listar() {
		return cargoHabilidadesRequeridaRepositorio.findAll();
	}

	@Override
	public CargoHabilidadesRequerida getCargoHabilidadesRequeridaPorId(int id) {
		return cargoHabilidadesRequeridaRepositorio.findById(id).orElse(null);
	}

	@Override
	public CargoHabilidadesRequerida saveCargoHabilidadesRequerida(CargoHabilidadesRequerida cargoHabilidadesRequerida) {
		return cargoHabilidadesRequeridaRepositorio.save(cargoHabilidadesRequerida);
	}

	@Override
	public void deleteCargoHabilidadesRequerida(int id) {
		cargoHabilidadesRequeridaRepositorio.deleteById(id);
	}
	public List<CargoHabilidadesRequerida> findByCargo(Cargo cargo) {
		return cargoHabilidadesRequeridaRepositorio.findByCargo(cargo);
	}

	public List<CargoHabilidadesRequerida> findByCargo_Id(Integer idCargo) {
		return cargoHabilidadesRequeridaRepositorio.findByCargo_Id(idCargo);
	}

	public List<CargoHabilidadesRequerida> findByHabilidadesBlandas(HabilidadesBlandas habilidad) {
		return cargoHabilidadesRequeridaRepositorio.findByHabilidadesBlandas(habilidad);
	}

	public List<CargoHabilidadesRequerida> findByHabilidadesBlandas_Id(Integer idHabilidadesBlandas) {
		return cargoHabilidadesRequeridaRepositorio.findByHabilidadesBlandas_Id(idHabilidadesBlandas);
	}

}

