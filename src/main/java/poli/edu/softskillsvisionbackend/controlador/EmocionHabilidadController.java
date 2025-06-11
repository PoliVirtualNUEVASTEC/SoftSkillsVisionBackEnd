package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidadBlandaHelper;
import poli.edu.softskillsvisionbackend.modelo.Emocion;
import poli.edu.softskillsvisionbackend.modelo.EmocionHabilidadesBlandas;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;
import poli.edu.softskillsvisionbackend.servicio.EmocionHabilidadesBlandasServicio;
import poli.edu.softskillsvisionbackend.servicio.HabilidadesBlandasServicio;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/emociones/habilidades")
@CrossOrigin(value = "http://localhost:4200")
public class EmocionHabilidadController {

	@Autowired
	HabilidadesBlandasServicio habilidadServicio;

	@Autowired
	EmocionHabilidadesBlandasServicio emocionHabilidadesBlandasServicio;

	@GetMapping("/getHabilidades")
	public Page<HabilidadesBlandas> getHabilidadesPageable(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
		Page<HabilidadesBlandas> lista = habilidadServicio.listarPageable(PageRequest.of(page, size));
		return lista;
	}

	@GetMapping("getHabilidad/{id_habilidades_blandas}")
	public HabilidadesBlandas getHabilidad(@PathVariable int id_habilidades_blandas){
		HabilidadesBlandas habilidadBlanda = new HabilidadesBlandas();
		habilidadBlanda = habilidadServicio.getHabilidadesBlandasPorId(id_habilidades_blandas);
		return habilidadBlanda;
	}

	@GetMapping("getHabilidadEmocion/{id_habilidades_blandas}")
	public List<EmocionHabilidadesBlandas> getHabilidadEmocion(@PathVariable int id_habilidades_blandas){
		List<EmocionHabilidadesBlandas> emocionHabilidadesBlandas = new ArrayList<EmocionHabilidadesBlandas>();
		HabilidadesBlandas habilidad = habilidadServicio.getHabilidadesBlandasPorId(id_habilidades_blandas);
		emocionHabilidadesBlandas = emocionHabilidadesBlandasServicio.findByHabilidades(habilidad);
		return emocionHabilidadesBlandas;
	}

	@PostMapping("/saveHabilidades")
	public HabilidadesBlandas saveHabilidades(@RequestBody HabilidadesBlandas habilidades){

		return habilidadServicio.saveHabilidadesBlandas(habilidades);
	}

	@PostMapping("/saveHabilidadesRango/{id_habilidades_blandas}")
	public EmocionHabilidadesBlandas saveHabilidadesRango(@RequestBody EmocionHabilidadesBlandas emocionHabilidadesBlandas, @PathVariable int id_habilidades_blandas){
		return emocionHabilidadesBlandasServicio.saveEmocionHabilidadesBlandas(emocionHabilidadesBlandas, id_habilidades_blandas);
	}
}
