package poli.edu.softskillsvisionbackend.servicio.interfaces;

import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;

import java.util.List;

public interface IHabilidadesBlandas {
	public List<HabilidadesBlandas> listar();
	public HabilidadesBlandas getHabilidadesBlandasPorId(int id_habilidades_blandas);
	public HabilidadesBlandas saveHabilidadesBlandas(HabilidadesBlandas habilidadesBlandas);
	public void deleteHabilidadesBlandas(int id_habilidades_blandas);
}
