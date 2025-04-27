package poli.edu.softskillsvisionbackend.modelo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "emocion")
@Getter
@Setter
public class Emocion {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_emocion;
	@JsonProperty("emotion")
	private String emotion;
	@JsonProperty("score")
	private double score;
}
