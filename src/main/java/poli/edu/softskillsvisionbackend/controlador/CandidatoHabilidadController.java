package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidadBlandaHelper;
import poli.edu.softskillsvisionbackend.servicio.CandidatoHabilidadServicio;

@RestController
@RequestMapping("/candidatos/habilidades")
@CrossOrigin(value = "http://localhost:4200")
public class CandidatoHabilidadController {

	@Autowired
	CandidatoHabilidadServicio candidatoHabilidadServicio;

	@GetMapping("getAll/pageable")
	public Page<CandidatoHabilidadBlandaHelper> getCandidatosHabPageable(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
		var lista = candidatoHabilidadServicio.listarPageable(PageRequest.of(page, size));
		return lista;
	}
}
