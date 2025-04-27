package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "cargo_entrevista")
public class CargoEntrevista {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_cargo_entrevista;

	@ManyToOne
	@JoinColumn(
			name = "id_cargo",
			foreignKey = @ForeignKey(name = "fk_id_cargo")
	)
	private Cargo cargo;

	@ManyToOne
	@JoinColumn(
			name = "id_entrevista",
			foreignKey = @ForeignKey(name = "fk_id_entrevista")
	)
	private Entrevista entrevista;

}
