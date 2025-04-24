package poli.edu.softskillsvisionbackend.modelo;

public enum Emociones {
	NEUTRO("NEUTRO"),
	FELICIDAD ("FELICIDAD"),
	TRISTEZA("TRISTEZA"),
	ENOJO("ENOJO"),
	MIEDO("MIEDO"),
	DESAGRADO("DESAGRADO"),
	SORPRESA("SORPRESA");

	private String descripcion;
	Emociones(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDescripcion() {
		return descripcion;
	}
}
