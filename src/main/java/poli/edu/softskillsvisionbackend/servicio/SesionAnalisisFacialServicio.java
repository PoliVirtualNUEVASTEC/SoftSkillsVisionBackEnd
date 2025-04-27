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
	public SesionAnalisisFacial getSesionAnalisisFacialPorId(int id_sesion_analisis_facial) {
		return sesionAnalisisFacialRepositorio.findById(id_sesion_analisis_facial).orElse(null);
	}

	@Override
	public SesionAnalisisFacial saveSesionAnalisisFacial(SesionAnalisisFacial sesionAnalisisFacial) {
		return sesionAnalisisFacialRepositorio.save(sesionAnalisisFacial);
	}

	@Override
	public void deleteSesionAnalisisFacial(int id_sesion_analisis_facial) {
		sesionAnalisisFacialRepositorio.deleteById(id_sesion_analisis_facial);
	}

	public SesionAnalisisFacial findByEntrevista(Entrevista entrevista){
		return sesionAnalisisFacialRepositorio.findByEntrevista(entrevista);

	}


}
