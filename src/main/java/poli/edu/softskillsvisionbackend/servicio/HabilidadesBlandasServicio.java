package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidadBlandaHelper;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;
import poli.edu.softskillsvisionbackend.repositorio.HabilidadesBlandasRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IHabilidadesBlandas;

import java.util.ArrayList;
import java.util.List;

@Service
public class HabilidadesBlandasServicio implements IHabilidadesBlandas {

	@Autowired
	HabilidadesBlandasRepositorio habilidadesBlandasRepositorio;

	@Override
	public List<HabilidadesBlandas> listar() {
		return habilidadesBlandasRepositorio.findAll();
	}

	@Override
	public HabilidadesBlandas getHabilidadesBlandasPorId(int id_habilidades_blandas) {
		return habilidadesBlandasRepositorio.findById(id_habilidades_blandas).orElse(null);
	}

	@Override
	public HabilidadesBlandas saveHabilidadesBlandas(HabilidadesBlandas habilidadesBlandas) {
		return habilidadesBlandasRepositorio.save(habilidadesBlandas);
	}

	@Override
	public void deleteHabilidadesBlandas(int id_habilidades_blandas) {
		habilidadesBlandasRepositorio.deleteById(id_habilidades_blandas);
	}

	public Page<HabilidadesBlandas> listarPageable(Pageable pageable) {

		List<HabilidadesBlandas> listaHabilidades = new ArrayList<>();

		listaHabilidades = listar();

		int start = Math.min((int) pageable.getOffset(), listaHabilidades.size());
		int end = Math.min(start + pageable.getPageSize(), listaHabilidades.size());

		listaHabilidades = listaHabilidades.subList(start, end);
		List<HabilidadesBlandas> sublista = listaHabilidades.subList(start, end);
		var pageHabilidades = new PageImpl<HabilidadesBlandas>(sublista,pageable,listaHabilidades.size());
		return pageHabilidades;
	}
}
