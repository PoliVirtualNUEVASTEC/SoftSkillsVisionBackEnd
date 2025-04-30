package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.CandidatoHabilidadBlandaHelper;
import poli.edu.softskillsvisionbackend.servicio.CandidatoHabilidadServicio;
import poli.edu.softskillsvisionbackend.servicio.RelacionEmocionHabilidadServicio;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("relacion/candidatos/habilidades")
@CrossOrigin(value = "http://localhost:4200")
public class CandidatoHabilidadRelController {

	@Autowired
	CandidatoHabilidadServicio emocionHabilidadServicio;



	@GetMapping("/getAll")
	public List<CandidatoHabilidadBlandaHelper> getAll() {
		List<CandidatoHabilidadBlandaHelper> lista = new ArrayList<>();
		lista = emocionHabilidadServicio.listarCandidatosConhabilidades();
		return lista;
	}

}
