package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@Table(name = "cargo")
@Getter
@Setter
public class Cargo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String nombre;
	private String descripcion;
	private String departamento;

	public Cargo (Cargo cargo){
		this.id = cargo.getId();
		this.nombre = cargo.getNombre();
		this.descripcion = cargo.getDescripcion();
		this.departamento = cargo.getDepartamento();
	}
}
