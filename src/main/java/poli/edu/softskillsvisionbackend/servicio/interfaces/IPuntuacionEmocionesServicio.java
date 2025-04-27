package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.PuntuacionEmociones;

import java.util.List;

public interface IPuntuacionEmocionesServicio {
	public List<PuntuacionEmociones> listar();
	public PuntuacionEmociones getPuntuacinesEmocionesPorId(int id_puntuacion_emociones);
	public PuntuacionEmociones savePuntuacionEmociones(PuntuacionEmociones puntuacionEmociones);
	public void deletePuntuacionEmociones(int id_puntuacion_emociones);
}
