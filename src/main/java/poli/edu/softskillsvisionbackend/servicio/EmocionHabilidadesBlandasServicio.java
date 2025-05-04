package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.*;
import poli.edu.softskillsvisionbackend.repositorio.EmocionHabilidadesBlandasRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IEmocionHabilidadesBlandasServicio;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmocionHabilidadesBlandasServicio implements IEmocionHabilidadesBlandasServicio {

	@Autowired
	private EmocionHabilidadesBlandasRepositorio emocionHabilidadesBlandasRepositorio;

	@Autowired
	private HabilidadesBlandasServicio habilidadesBlandasServicio;

	@Override
	public List<EmocionHabilidadesBlandas> listar() {
		return this.emocionHabilidadesBlandasRepositorio.findAll();
	}

	@Override
	public EmocionHabilidadesBlandas getEmocionHabilidadesBlandasPorId(int id) {
		return this.emocionHabilidadesBlandasRepositorio.findById(id).orElse(null);
	}

	@Override
	public EmocionHabilidadesBlandas saveEmocionHabilidadesBlandas(EmocionHabilidadesBlandas emocionHabilidadesBlandas) {
		return this.emocionHabilidadesBlandasRepositorio.save(emocionHabilidadesBlandas);
	}

	@Override
	public void deleteEmocionHabilidadesBlandas(int id) {
		this.emocionHabilidadesBlandasRepositorio.deleteById(id);
	}

	public List<Emocion> findByEmocion(Emocion emocion){
		return this.emocionHabilidadesBlandasRepositorio.findByEmocion(emocion);

	}
	public List<EmocionHabilidadesBlandas> findByHabilidades( HabilidadesBlandas habilidad ){
		return this.emocionHabilidadesBlandasRepositorio.findByHabilidadesBlandas(habilidad);
	}

	public void deleteAllHabilidadBlanda( int id_habilidades_blandas ){
		HabilidadesBlandas habilidad = new HabilidadesBlandas();
		habilidad = habilidadesBlandasServicio.getHabilidadesBlandasPorId(id_habilidades_blandas);

		this.emocionHabilidadesBlandasRepositorio.deleteByHabilidadesBlandas(habilidad);
	}

}
