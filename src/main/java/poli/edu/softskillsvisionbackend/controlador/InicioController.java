package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.*;
import poli.edu.softskillsvisionbackend.repositorio.PuntuacionEmocionesRepositorio;
import poli.edu.softskillsvisionbackend.servicio.CandidatoServicio;
import poli.edu.softskillsvisionbackend.servicio.EmocionServicio;
import poli.edu.softskillsvisionbackend.servicio.PuntuacionEmocionesServicio;
import poli.edu.softskillsvisionbackend.servicio.RelacionEmocionHabilidadServicio;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin(value = "http://localhost:4200")
public class InicioController {

	private final EmocionServicio emocionServicio;
	private final PuntuacionEmocionesRepositorio puntuacionEmocionesRepositorio;
	private Candidato candidato;
	private PuntuacionEmociones puntuacionEmociones;
	private CandidatoServicio candidatoServicio;
	private PuntuacionEmocionesServicio puntuacionEmocionesServicio;
	private RelacionEmocionHabilidadServicio relacionEmocionHabilidadServicio;


	public InicioController(EmocionServicio emocionServicio,
							CandidatoServicio candidatoServicio,
							PuntuacionEmocionesServicio puntuacionEmocionesServicio,
							PuntuacionEmocionesRepositorio puntuacionEmocionesRepositorio,
							RelacionEmocionHabilidadServicio relacionEmocionHabilidadServicio) {
		this.emocionServicio = emocionServicio;
		this.candidatoServicio = candidatoServicio;
		this.puntuacionEmocionesServicio = puntuacionEmocionesServicio;
		this.puntuacionEmocionesRepositorio = puntuacionEmocionesRepositorio;
		this.relacionEmocionHabilidadServicio = relacionEmocionHabilidadServicio;
	}

	//Petición al servicio de Python de analisis facial y obtención de emociones
	@GetMapping("/getEmociones")
	public void getEmociones(@RequestParam String file_id,@RequestParam int id_cargo){
		List<EmocionHelper> listaEmociones = emocionServicio.getEmocion(file_id, "http://localhost:8000/analyze-drive?file_id=");
		puntuacionEmocionesServicio.saveCandidatoAndPuntuacion(listaEmociones, file_id, false,null, null, id_cargo);


	}

	@GetMapping("/getCandidatos")
	public Page<PuntuacionEmociones> getCandidatos(@RequestParam(defaultValue = "0") int page,
										 @RequestParam(defaultValue = "10") int size){
		return candidatoServicio.listar(PageRequest.of(page, size));
	}

	@GetMapping("/RelacionEmocionConHabilidad")
	public List<CandidatoHabilidadBlandaHelper> habilidadesConHabilidad(){
		List<CandidatoHabilidadBlandaHelper> listaCandidatoHabilidadBlandaHelper = new ArrayList<>();
		listaCandidatoHabilidadBlandaHelper = relacionEmocionHabilidadServicio.comparePuntuacionToRango();
		return listaCandidatoHabilidadBlandaHelper;
	}

}
