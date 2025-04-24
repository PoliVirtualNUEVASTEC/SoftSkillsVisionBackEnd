package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidadBlandaHelper;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;

import java.util.List;

public interface IRelacionEmocionHabilidadServicio {


	public List<CandidatoHabilidadBlandaHelper> comparePuntuacionToRango();
}
