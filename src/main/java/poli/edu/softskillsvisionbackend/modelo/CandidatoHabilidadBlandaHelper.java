package poli.edu.softskillsvisionbackend.modelo;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CandidatoHabilidadBlandaHelper {

	Candidato candidato;
	List<HabilidadesBlandas> habilidadesBlandas;


	public CandidatoHabilidadBlandaHelper (CandidatoHabilidadBlandaHelper andidatoHabilidadBlandaHelper) {
		this.candidato = andidatoHabilidadBlandaHelper.candidato;
		this.habilidadesBlandas = andidatoHabilidadBlandaHelper.habilidadesBlandas;
	}

}
