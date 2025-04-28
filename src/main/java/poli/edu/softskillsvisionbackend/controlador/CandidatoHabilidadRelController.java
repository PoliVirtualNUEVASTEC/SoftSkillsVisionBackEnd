package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
	private RelacionEmocionHabilidadServicio relacionEmocionHabilidadServicio;

	@GetMapping("/getAll")
	public List<CandidatoHabilidadBlandaHelper> getAll() {
		List<CandidatoHabilidadBlandaHelper> lista = new ArrayList<>();
		lista = relacionEmocionHabilidadServicio.listarCandidatosConhabilidades();
		return lista;
	}
}
