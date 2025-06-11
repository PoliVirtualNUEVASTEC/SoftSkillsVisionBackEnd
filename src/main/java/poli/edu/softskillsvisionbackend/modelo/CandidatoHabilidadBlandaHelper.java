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


	public CandidatoHabilidadBlandaHelper (CandidatoHabilidadBlandaHelper candidatoHabilidadBlandaHelper) {
		this.candidato = candidatoHabilidadBlandaHelper.candidato;
		this.habilidadesBlandas = candidatoHabilidadBlandaHelper.habilidadesBlandas;
	}

}
