package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.CargoEntrevista;


import java.util.List;

public interface ICargoEntrevistaServicio {
	public List<CargoEntrevista> listar();
	public CargoEntrevista getCargoEntrevistaPorId(int id_cargo_entrevista);
	public CargoEntrevista saveCargoEntrevista(CargoEntrevista cargoEntrevista);
	public void deleteCargoEntrevista(int id_cargo_entrevista);
}
