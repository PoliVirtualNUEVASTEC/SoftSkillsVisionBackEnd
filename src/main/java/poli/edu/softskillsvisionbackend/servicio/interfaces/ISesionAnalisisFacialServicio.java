package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.SesionAnalisisFacial;

import java.util.List;

public interface ISesionAnalisisFacialServicio {
	public List<SesionAnalisisFacial> listar();
	public SesionAnalisisFacial getSesionAnalisisFacialPorId(int id_sesion_analisis_facial);
	public SesionAnalisisFacial saveSesionAnalisisFacial(SesionAnalisisFacial sesionAnalisisFacial);
	public void deleteSesionAnalisisFacial(int id_sesion_analisis_facial);
}
