package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.Emocion;
import poli.edu.softskillsvisionbackend.modelo.EmocionHelper;
import poli.edu.softskillsvisionbackend.servicio.EmocionServicio;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InicioController {

	private final EmocionServicio emocionServicio;

	public InicioController(EmocionServicio emocionServicio) {
		this.emocionServicio = emocionServicio;
	}

	@GetMapping("/getEmociones")
	public List<EmocionHelper> getEmociones(@RequestParam String file_id){
		var json = emocionServicio.getEmocion(file_id, "http://localhost:8000/analyze-drive?file_id=");
		return json;
	}
}
