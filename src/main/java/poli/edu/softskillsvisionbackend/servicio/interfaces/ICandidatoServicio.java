package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.Candidato;

import java.util.List;

public interface ICandidatoServicio {
	public List<Candidato> listar();
	public Candidato getCandidatoPorId(int id);
	public Candidato saveCandidadto(Candidato candidato);
	public void deleteCandidato(int id);
}
