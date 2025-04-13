package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.Emocion;

import java.util.List;

public interface IEmocionServicio {
	public List<Emocion> listar();
	public Emocion getEmocionPorId(int id);
	public Emocion saveEmocion(Emocion emocion);
	public void deleteEmocion(int id);
}
