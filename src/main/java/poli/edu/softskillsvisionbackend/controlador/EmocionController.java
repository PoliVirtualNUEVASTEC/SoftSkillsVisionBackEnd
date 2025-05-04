package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import poli.edu.softskillsvisionbackend.modelo.Emocion;
import poli.edu.softskillsvisionbackend.servicio.EmocionServicio;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/emociones")
@CrossOrigin(value = "http://localhost:4200")
public class EmocionController {

	@Autowired
	EmocionServicio	emocionServicio;

	@GetMapping("/getEmociones")
	public List<Emocion> getEmociones(){
		List<Emocion> lista = new ArrayList<>();
		lista = emocionServicio.listar();
		return lista;
	}

}
