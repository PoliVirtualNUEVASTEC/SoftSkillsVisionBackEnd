package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidad;

import java.util.List;

public interface ICandidatoHabilidadServicio {
	public List<CandidatoHabilidad> listar();
	public CandidatoHabilidad getCandidatoPorId(int id_candidato_habilidad);
	public CandidatoHabilidad saveCandidatoHabilidad(CandidatoHabilidad candidatoHabilidad);
	public void deleteCandidatoHabilidad(int id_candidato_habilidad);
}
