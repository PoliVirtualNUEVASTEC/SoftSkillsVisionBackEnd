package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "puntuacion_emociones")
public class PuntuacionEmociones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
	@ManyToOne
	@JoinColumn(
			name = "id_candidato",
			foreignKey = @ForeignKey(name = "id_candidato")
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
		this.id = puntuacionEmociones.getId();
		this.candidato = puntuacionEmociones.getCandidato();
		this.puntuacion_felicidad = puntuacionEmociones.getPuntuacion_felicidad();
		this.puntuacion_enojo = puntuacionEmociones.getPuntuacion_enojo();
		this.puntuacion_desagrado = puntuacionEmociones.getPuntuacion_desagrado();
		this.puntuacion_miedo = puntuacionEmociones.getPuntuacion_miedo();
		this.puntuacion_tristeza = puntuacionEmociones.getPuntuacion_tristeza();
		this.puntuacion_sorpresa = puntuacionEmociones.getPuntuacion_sorpresa();
		this.puntuacion_neutro = puntuacionEmociones.getPuntuacion_neutro();
	}

}
