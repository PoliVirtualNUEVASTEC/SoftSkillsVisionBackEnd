package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;
import poli.edu.softskillsvisionbackend.repositorio.HabilidadesBlandasRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IHabilidadesBlandas;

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
}
