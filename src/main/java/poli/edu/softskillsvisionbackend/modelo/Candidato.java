package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@AllArgsConstructor
@Getter
@Setter
@Table(name = "candidato")
public class Candidato {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_candidato;
	private String primerApellido;
	private String segundoApellido;
	private String primerNombre;
	private String segundoNombre;
	private String correo;
	private boolean consentimientoDatos;
	private LocalDate fechaRegistro;
	//private LocalDate fechaNacimiento;
	private String rangoEdad;
	private String genero;

	public void setPrimerNombreApellidoFromVideoname(String nombreVideo) {
		String[] splitNombre = nombreVideo.split("_");
		this.primerNombre = splitNombre[0];
		this.primerApellido = splitNombre[1];
	}

	public Candidato() {
		this.segundoApellido = "";
		this.segundoNombre = "";
		this.correo = "";
		this.consentimientoDatos = false;
		this.fechaRegistro = LocalDate.now();
		//this.fechaNacimiento = LocalDate.now();
		this.genero = genero;
		this.rangoEdad = rangoEdad;
	}
	public Candidato (Candidato candidato){
		this.id_candidato = candidato.getId_candidato();
		this.primerApellido = candidato.getPrimerApellido();
		this.segundoApellido = candidato.getSegundoApellido();
		this.primerNombre = candidato.getPrimerNombre();
		this.segundoNombre = candidato.getSegundoNombre();
		this.correo = candidato.getCorreo();
		this.consentimientoDatos = candidato.isConsentimientoDatos();
		this.fechaRegistro = candidato.getFechaRegistro();
		//this.fechaNacimiento = candidato.getFechaNacimiento();
		this.genero = candidato.getGenero();
		this.rangoEdad = candidato.getRangoEdad();
		
	}


}
