package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
//import javax.persistence.EntityNotFoundException;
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
		var lista = this.emocionHabilidadesBlandasRepositorio.findAll();
		lista.sort((a, b) -> Integer.compare(a.getHabilidadesBlandas().getId_habilidades_blandas(), b.getHabilidadesBlandas().getId_habilidades_blandas()));
		return lista;
	}

	@Override
	public EmocionHabilidadesBlandas getEmocionHabilidadesBlandasPorId(int id) {
		return this.emocionHabilidadesBlandasRepositorio.findById(id).orElse(null);
	}

	 // o jakarta.persistence.EntityNotFoundException según tu versión de Spring Boot/JPA

// ... otras importaciones

	@Override
	public EmocionHabilidadesBlandas saveEmocionHabilidadesBlandas(EmocionHabilidadesBlandas emocionHabilidadesBlandas, int id_habilidades_blandas) {



		return emocionHabilidadesBlandasRepositorio.save(emocionHabilidadesBlandas);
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
