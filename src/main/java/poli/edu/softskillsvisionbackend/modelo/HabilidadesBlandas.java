package poli.edu.softskillsvisionbackend.modelo;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "habilidades_blandas")
public class HabilidadesBlandas {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_habilidades_blandas;
	private String nombre;
	private String descripcion;
	@OneToMany(mappedBy = "habilidad")
	private List<CandidatoHabilidad> candidatos;
}
