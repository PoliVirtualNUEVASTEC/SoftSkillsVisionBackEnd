package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "emocion_habilidad_blanda")
public class EmocionHabilidadesBlandas {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_emocion_habilidad_blanda;
	@ManyToOne
	@JoinColumn(
			name = "id_emocion",
			foreignKey = @ForeignKey(name = "fk_id_emocion")
			)
	private Emocion emocion;

	@ManyToOne
	@JoinColumn(
			name = "id_habilidad",
			foreignKey = @ForeignKey(name = "fk_id_habilidad")
			)
	private HabilidadesBlandas habilidadesBlandas;
	private double rango_min;
	private double rango_max;
}
