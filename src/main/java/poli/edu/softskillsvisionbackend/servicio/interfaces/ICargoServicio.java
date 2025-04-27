package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.Cargo;

import java.util.List;

public interface ICargoServicio {
	public List<Cargo> listar();
	public Cargo getCargoPorId(int id_cargo);
	public Cargo saveCargoServicio(Cargo cargo);
	public void deleteCargo(int id_cargo);
}
