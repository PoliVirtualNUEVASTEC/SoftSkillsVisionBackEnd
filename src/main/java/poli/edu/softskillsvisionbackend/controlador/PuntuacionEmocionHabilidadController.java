package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.EmocionHabilidadesBlandas;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;
import poli.edu.softskillsvisionbackend.servicio.EmocionHabilidadesBlandasServicio;
import poli.edu.softskillsvisionbackend.servicio.HabilidadesBlandasServicio;

import java.util.List;

@RestController
@RequestMapping("puntuacion")
@CrossOrigin(value = "http://localhost:4200")
public class PuntuacionEmocionHabilidadController {

	private final HabilidadesBlandasServicio habilidadesBlandasServicio;
	private final EmocionHabilidadesBlandasServicio emocionesHabilidadServicio;

	public PuntuacionEmocionHabilidadController(
			HabilidadesBlandasServicio HBServicio,
			EmocionHabilidadesBlandasServicio PEServicio
			) {
		this.habilidadesBlandasServicio = HBServicio;
		this.emocionesHabilidadServicio = PEServicio;
	}

	@GetMapping("/habilidades/getPuntuaciones/{id_habilidades_blandas}")
	public List<EmocionHabilidadesBlandas> getPuntuaciones(@PathVariable int id_habilidades_blandas) {
		HabilidadesBlandas habilidad = this.habilidadesBlandasServicio.getHabilidadesBlandasPorId(id_habilidades_blandas);
		List<EmocionHabilidadesBlandas> lista = this.emocionesHabilidadServicio.findByHabilidades(habilidad);
		lista.sort((a,b) -> a.getEmocion().getEmotion().compareTo(b.getEmocion().getEmotion()));
		return lista;
	}
}
