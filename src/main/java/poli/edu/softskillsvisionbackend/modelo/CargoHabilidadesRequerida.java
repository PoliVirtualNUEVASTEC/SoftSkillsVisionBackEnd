package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "cargo_habilidades_requerida")
public class CargoHabilidadesRequerida {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@ManyToOne
	@JoinColumn(
			name = "id_cargo",
			foreignKey = @ForeignKey(name = "id_cargo")
	)
	private Cargo cargo;
	@ManyToOne
	@JoinColumn(
			name = "id_habilidad",
			foreignKey = @ForeignKey(name = "id_habilidad")
	)
	private HabilidadesBlandas habilidadesBlandas;

}
