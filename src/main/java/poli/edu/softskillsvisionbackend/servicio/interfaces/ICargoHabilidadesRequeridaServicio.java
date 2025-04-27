package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.CargoHabilidadesRequerida;

import java.util.List;

public interface ICargoHabilidadesRequeridaServicio {
	public List<CargoHabilidadesRequerida> listar();
	public CargoHabilidadesRequerida getCargoHabilidadesRequeridaPorId(int id_cargo_habilidades_requerida);
	public CargoHabilidadesRequerida saveCargoHabilidadesRequerida(CargoHabilidadesRequerida cargoHabilidadesRequerida);
	public void deleteCargoHabilidadesRequerida(int id_cargo_habilidades_requerida);
}
