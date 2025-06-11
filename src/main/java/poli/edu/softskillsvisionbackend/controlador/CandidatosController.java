package poli.edu.softskillsvisionbackend.controlador;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.Candidato;
import poli.edu.softskillsvisionbackend.servicio.CandidatoServicio;

@RestController
@RequestMapping("candidato")
@CrossOrigin(value = "http://localhost:4200")
public class CandidatosController {

	@Autowired
	CandidatoServicio candidatoServicio;

	 @GetMapping("/getCandidato/{id_candidato}")
	 public Candidato getCandidato(@PathVariable int id_candidato){
		 Candidato candidato = new Candidato();
		 candidato = candidatoServicio.getCandidatoPorId(id_candidato);

		 return candidato;
	 }

	@PutMapping("/editar/candidato/{id}")
	public ResponseEntity<Candidato> activarCandidato(@PathVariable int id, @RequestBody Candidato candidato){
		Candidato candidatoActualizar = new Candidato();
		candidatoActualizar = candidatoServicio.getCandidatoPorId(id);

		if(candidatoActualizar != null){

			candidatoActualizar.setId_candidato(id);
			candidatoActualizar.setFechaRegistro(candidato.getFechaRegistro());
			candidatoActualizar.setGenero(candidato.getGenero());
			candidatoActualizar.setCorreo(candidato.getCorreo());
			//candidatoActualizar.setFechaNacimiento(candidato.getFechaNacimiento());
			candidatoActualizar.setRangoEdad(candidato.getRangoEdad());
			candidatoActualizar.setConsentimientoDatos(candidato.isConsentimientoDatos());
			candidatoActualizar.setPrimerApellido(candidato.getPrimerApellido());
			candidatoActualizar.setPrimerNombre(candidato.getPrimerNombre());
			candidatoActualizar.setSegundoApellido(candidato.getSegundoApellido());
			candidatoActualizar.setSegundoNombre(candidato.getSegundoNombre());

			candidatoServicio.saveCandidato(candidatoActualizar);
			return ResponseEntity.ok(candidatoActualizar);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
}
