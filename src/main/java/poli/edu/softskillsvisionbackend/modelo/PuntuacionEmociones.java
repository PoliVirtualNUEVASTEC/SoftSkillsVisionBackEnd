package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table(name = "puntuacion_emociones")
public class PuntuacionEmociones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_puntuacion_emociones;
	@ManyToOne
	@JoinColumn(
			name = "id_candidato",
			foreignKey = @ForeignKey(name = "fk_id_candidato")
	)
	private Candidato candidato;
	private double puntuacion_felicidad;
	private double puntuacion_enojo;
	private double puntuacion_desagrado;
	private double puntuacion_miedo;
	private double puntuacion_tristeza;
	private double puntuacion_sorpresa;
	private double puntuacion_neutro;

	public PuntuacionEmociones(PuntuacionEmociones puntuacionEmociones) {
		this.id_puntuacion_emociones = puntuacionEmociones.getId_puntuacion_emociones();
		this.candidato = puntuacionEmociones.getCandidato();
		this.puntuacion_felicidad = puntuacionEmociones.getPuntuacion_felicidad();
		this.puntuacion_enojo = puntuacionEmociones.getPuntuacion_enojo();
		this.puntuacion_desagrado = puntuacionEmociones.getPuntuacion_desagrado();
		this.puntuacion_miedo = puntuacionEmociones.getPuntuacion_miedo();
		this.puntuacion_tristeza = puntuacionEmociones.getPuntuacion_tristeza();
		this.puntuacion_sorpresa = puntuacionEmociones.getPuntuacion_sorpresa();
		this.puntuacion_neutro = puntuacionEmociones.getPuntuacion_neutro();
	}

	public PuntuacionEmociones() {

	}

	public PuntuacionEmociones(Candidato candidato, double puntuacion_felicidad, double puntuacion_enojo, double puntuacion_desagrado, double puntuacion_miedo, double puntuacion_tristeza, double puntuacion_sorpresa, double puntuacion_neutro) {
		this.candidato = candidato;
		this.puntuacion_felicidad = puntuacion_felicidad;
		this.puntuacion_enojo = puntuacion_enojo;
		this.puntuacion_desagrado = puntuacion_desagrado;
		this.puntuacion_miedo = puntuacion_miedo;
		this.puntuacion_tristeza = puntuacion_tristeza;
		this.puntuacion_sorpresa = puntuacion_sorpresa;
		this.puntuacion_neutro = puntuacion_neutro;
	}
}
