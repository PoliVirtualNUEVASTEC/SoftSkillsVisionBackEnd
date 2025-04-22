package poli.edu.softskillsvisionbackend.controlador;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import poli.edu.softskillsvisionbackend.modelo.Cargo;
import poli.edu.softskillsvisionbackend.servicio.CargoServicio;

@RestController
@RequestMapping("api/cargo")
@CrossOrigin(value = "http://localhost:4200")
public class CargoController {

	private final CargoServicio cargoServicio;
	public CargoController(CargoServicio cargoServicio) {this.cargoServicio = cargoServicio;}

	@GetMapping("/getCargos")
	public Page<Cargo> getCandidatos(@RequestParam(defaultValue = "0") int page,
												   @RequestParam(defaultValue = "10") int size){
		return cargoServicio.listar(PageRequest.of(page, size));
	}

}
