package poli.edu.softskillsvisionbackend.servicio.interfaces;


import poli.edu.softskillsvisionbackend.modelo.EmocionHabilidadesBlandas;

import java.util.List;

public interface IEmocionHabilidadesBlandasServicio {

	public List<EmocionHabilidadesBlandas> listar();
	public EmocionHabilidadesBlandas getEmocionHabilidadesBlandasPorId(int id);
	public EmocionHabilidadesBlandas saveEmocionHabilidadesBlandas(EmocionHabilidadesBlandas emocionHabilidadesBlandas);
	public void deleteEmocionHabilidadesBlandas(int id);

}
