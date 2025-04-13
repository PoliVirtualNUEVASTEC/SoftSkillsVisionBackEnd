package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "candidato")
public class Candidato {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String primerApellido;
	private String segundoApellido;
	private String primerNombre;
	private String segundoNombre;
	private String correo;
	private boolean consentimientoDatos;
	LocalDate fechaRegistro;
	LocalDate fechaNacimiento;
	String genero;

}
