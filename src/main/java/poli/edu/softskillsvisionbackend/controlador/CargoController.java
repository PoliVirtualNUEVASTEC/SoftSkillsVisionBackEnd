package poli.edu.softskillsvisionbackend.controlador;


import org.slf4j.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.Cargo;
import poli.edu.softskillsvisionbackend.servicio.CargoServicio;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api/cargo")
@CrossOrigin(value = "http://localhost:4200")
public class CargoController {

	private final CargoServicio cargoServicio;
	public CargoController(CargoServicio cargoServicio) {this.cargoServicio = cargoServicio;}
	private static final Logger logger =
			LoggerFactory.getLogger(CargoController.class);
	@GetMapping("/getCargos")
	public Page<Cargo> getCandidatos(@RequestParam(defaultValue = "0") int page,
												   @RequestParam(defaultValue = "10") int size){
		logger.info("Obtiendo cargos");
		return cargoServicio.listar(PageRequest.of(page, size));
	}

	@PostMapping("/addCargo")
	public Cargo guardarCargo(@RequestBody Cargo cargo){
		logger.info("Guardando Cargo");
		return cargoServicio.saveCargoServicio(cargo);
	}

	@PutMapping("/updateCargo/{id}")
	public Cargo editarCargo(@PathVariable int id, @RequestBody Cargo cargo){
		Cargo cargo1 = new Cargo();
		cargo1 = cargoServicio.getCargoPorId(cargo.getId_cargo());
		cargo1.setNombre(cargo.getNombre());
		cargo1.setDescripcion(cargo.getDescripcion());
		return cargoServicio.saveCargoServicio(cargo1);
	}

	@DeleteMapping("/deleteCargo/{id}")
	public ResponseEntity<Map<String, Boolean>> eliminarCargo(@PathVariable int id){
		Cargo cargo = new Cargo();
		Map<String, Boolean> respuesta = new HashMap<>();
		cargo = cargoServicio.getCargoPorId(id);

		if (cargo != null) {
			cargoServicio.deleteCargo(id);
			respuesta.put("eliminado", Boolean.TRUE);
		}{
			respuesta.put("Cargo no eliminado", Boolean.FALSE);
		}
		return ResponseEntity.ok(respuesta);
	}


}
