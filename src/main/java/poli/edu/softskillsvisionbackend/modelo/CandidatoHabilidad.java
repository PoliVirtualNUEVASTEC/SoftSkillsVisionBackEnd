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
@Table(name = "candidato_habilidad")
public class CandidatoHabilidad {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_candidato_habilidad;

	@ManyToOne
	@JoinColumn(name = "id_candidato")
	private Candidato candidato;

	@ManyToOne
	@JoinColumn(name = "id_habilidad")
	private HabilidadesBlandas habilidad;

	public CandidatoHabilidad ( CandidatoHabilidad candidatoHabilidad ){
		this.candidato = candidatoHabilidad.getCandidato();
		this.habilidad = candidatoHabilidad.getHabilidad();
	}
}
