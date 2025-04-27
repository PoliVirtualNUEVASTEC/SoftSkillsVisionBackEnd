package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.Entrevista;

import java.util.List;

public interface IEntrevistaServicio {
	public List<Entrevista> listar();
	public Entrevista getEntrevistaPorId(int id_entrevista);
	public Entrevista saveEntrevista(Entrevista entrevista);
	public void deleteEntrevista(int id_entrevista);
}
