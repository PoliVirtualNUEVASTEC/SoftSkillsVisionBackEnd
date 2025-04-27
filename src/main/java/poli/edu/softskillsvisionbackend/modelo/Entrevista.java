package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "entrevista")
@Getter
@Setter
public class Entrevista {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_entrevista;
	@ManyToOne
	@JoinColumn(
			name = "id_candidato",
			foreignKey = @ForeignKey(name = "id_candidato_fk")
	)
	private Candidato candidato;
	private LocalDate fecha;
	private String urlGrabacion;
	private String estado;
	private LocalDate fechaRegistro;
}
