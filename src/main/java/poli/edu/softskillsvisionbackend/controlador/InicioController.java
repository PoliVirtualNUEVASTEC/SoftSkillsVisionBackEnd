package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.*;
import poli.edu.softskillsvisionbackend.repositorio.PuntuacionEmocionesRepositorio;
import poli.edu.softskillsvisionbackend.servicio.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin(value = "http://localhost:4200")
public class InicioController {

	private final EmocionServicio emocionServicio;
	private final PuntuacionEmocionesRepositorio puntuacionEmocionesRepositorio;
	//private Candidato candidato;
	private PuntuacionEmociones puntuacionEmociones;
	private CandidatoServicio candidatoServicio;
	private PuntuacionEmocionesServicio puntuacionEmocionesServicio;
	private RelacionEmocionHabilidadServicio relacionEmocionHabilidadServicio;
	private CandidatoHabilidadServicio candidatoHabilidadServicio;

	private final String urlPython = "http://localhost:8000/analyze-drive?file_id=";

	public InicioController(EmocionServicio emocionServicio,
							CandidatoServicio candidatoServicio,
							CandidatoHabilidadServicio candidatoHabilidadServicio,
							PuntuacionEmocionesServicio puntuacionEmocionesServicio,
							PuntuacionEmocionesRepositorio puntuacionEmocionesRepositorio,
							RelacionEmocionHabilidadServicio relacionEmocionHabilidadServicio) {
		this.emocionServicio = emocionServicio;
		this.candidatoServicio = candidatoServicio;
		this.candidatoHabilidadServicio = candidatoHabilidadServicio;
		this.puntuacionEmocionesServicio = puntuacionEmocionesServicio;
		this.puntuacionEmocionesRepositorio = puntuacionEmocionesRepositorio;
		this.relacionEmocionHabilidadServicio = relacionEmocionHabilidadServicio;
	}

	//Petición al servicio de Python de analisis facial y obtención de emociones
	//https://drive.google.com/drive/folders/1SIiUPEmfQCwFfO3JIqGRlWjIKkQBqQkw?usp=sharing
	@GetMapping("/procesar/videos/google-drive")
	public void getEmociones(@RequestParam String file_id){
		String id = emocionServicio.getFile_Id(file_id);


		List<EmocionHelper> listaEmociones = emocionServicio.getEmocion(id, urlPython);

		this.puntuacionEmocionesServicio.saveCandidatoAndPuntuacion(listaEmociones, file_id);
		this.candidatoHabilidadServicio.comparePuntuacionToRango();

	}

	@GetMapping("/getCandidatos")
	public Page<PuntuacionEmociones> getCandidatos(@RequestParam(defaultValue = "0") int page,
										 @RequestParam(defaultValue = "10") int size){
		return candidatoServicio.listar(PageRequest.of(page, size));
	}

	@GetMapping("/RelacionEmocionConHabilidad")
	public List<CandidatoHabilidadBlandaHelper> habilidadesConHabilidad(){
		List<CandidatoHabilidadBlandaHelper> listaCandidatoHabilidadBlandaHelper = new ArrayList<>();

		return listaCandidatoHabilidadBlandaHelper;
	}

}
