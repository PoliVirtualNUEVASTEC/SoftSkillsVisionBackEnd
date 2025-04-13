package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.Entrevista;
import poli.edu.softskillsvisionbackend.modelo.SesionAnalisisFacial;
import poli.edu.softskillsvisionbackend.repositorio.SesionAnalisisFacialRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.ISesionAnalisisFacialServicio;

import java.util.List;

@Service
public class SesionAnalisisFacialServicio implements ISesionAnalisisFacialServicio {

	@Autowired
	SesionAnalisisFacialRepositorio sesionAnalisisFacialRepositorio;


	@Override
	public List<SesionAnalisisFacial> listar() {
		return sesionAnalisisFacialRepositorio.findAll();
	}

	@Override
	public SesionAnalisisFacial getSesionAnalisisFacialPorId(int id) {
		return sesionAnalisisFacialRepositorio.findById(id).orElse(null);
	}

	@Override
	public SesionAnalisisFacial saveSesionAnalisisFacial(SesionAnalisisFacial sesionAnalisisFacial) {
		return sesionAnalisisFacialRepositorio.save(sesionAnalisisFacial);
	}

	@Override
	public void deleteSesionAnalisisFacial(int id) {
		sesionAnalisisFacialRepositorio.deleteById(id);
	}

	public List<SesionAnalisisFacial> findByEntrevista(Entrevista entrevista){
		return sesionAnalisisFacialRepositorio.findByEntrevista(entrevista);

	}

	public List<SesionAnalisisFacial> findByEntrevista_Id(Integer idEntrevista){
		return sesionAnalisisFacialRepositorio.findByEntrevista_Id(idEntrevista);
	}
}
