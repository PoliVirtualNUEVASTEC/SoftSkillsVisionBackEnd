package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "cargo_habilidades_requeridas")
public class CargoHabilidadesRequerida {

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
