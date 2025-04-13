package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Emocion;
import poli.edu.softskillsvisionbackend.repositorio.EmocionRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IEmocionServicio;

import java.util.List;

@Service
public class EmocionServicio implements IEmocionServicio {

	@Autowired
	EmocionRepositorio emocionRepositorio;

	@Override
	public List<Emocion> listar() {
		return emocionRepositorio.findAll();
	}

	@Override
	public Emocion getEmocionPorId(int id) {
		return emocionRepositorio.findById(id).orElse(null);
	}

	@Override
	public Emocion saveEmocion(Emocion emocion) {
		return emocionRepositorio.save(emocion);
	}

	@Override
	public void deleteEmocion(int id) {
		emocionRepositorio.deleteById(id);
	}
}
