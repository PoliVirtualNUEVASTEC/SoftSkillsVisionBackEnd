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
	private float puntuacion_felicidad;
	private float puntuacion_enojo;
	private float puntuacion_desagrado;
	private float puntuacion_miedo;
	private float puntuacion_tristeza;
	private float puntuacion_sorpresa;
	private float puntuacion_neutro;
}
