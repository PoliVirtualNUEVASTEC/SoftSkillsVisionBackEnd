package poli.edu.softskillsvisionbackend.modelo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class EmocionHelper {
	private String id_video;
	private String nombre_video;
	private List<Emocion> emocions;

	@JsonProperty("id")
	public String getId_video() {
		return id_video;
	}

	public void setId_video(String id_video) {
		this.id_video = id_video;
	}

	@JsonProperty("nombre")
	public String getNombre_video() {
		return nombre_video;
	}

	public void setNombre_video(String nombre_video) {
		this.nombre_video = nombre_video;
	}
	@JsonProperty("emociones")
	public List<Emocion> getEmocions() {
		return emocions;
	}

	public void setEmocions(List<Emocion> emocions) {
		this.emocions = emocions;
	}
}
