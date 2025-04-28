package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.*;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IHabilidadesBlandas;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IRelacionEmocionHabilidadServicio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class RelacionEmocionHabilidadServicio implements IRelacionEmocionHabilidadServicio {
	//Lista de puntuación de emociones
	private List<PuntuacionEmociones> listaPuntuaciones;
	private PuntuacionEmocionesServicio puntuacionEmocionesServicio;

	//Lista de habilidades
	private List<HabilidadesBlandas> listaHB;
	private HabilidadesBlandasServicio HBServicio;

	//Private
	List<Emocion> listaEmociones = new ArrayList<>();
	EmocionServicio emocionServicio;

	//Lista de relación emociones - habilidades blandas
	private List<EmocionHabilidadesBlandas> listaEmHB;
	private EmocionHabilidadesBlandasServicio emocionHabilidadesServicio;

	private CandidatoHabilidadBlandaHelper candidatosHabilidadBlandaHelper;
	private List<CandidatoHabilidadBlandaHelper> candidatosHBHelper;
	private HabilidadesBlandas habilidadesBlandas;

	public RelacionEmocionHabilidadServicio(PuntuacionEmocionesServicio puntuacionEmocionesServicio,
											HabilidadesBlandasServicio habilidadesBlandasServicio,
											EmocionHabilidadesBlandasServicio emocionHabilidadesServicio,
											EmocionServicio emocionServicio) {

		this.puntuacionEmocionesServicio = puntuacionEmocionesServicio;
		this.HBServicio = habilidadesBlandasServicio;
		this.emocionHabilidadesServicio = emocionHabilidadesServicio;
		this.emocionServicio = emocionServicio;

	}


	@Override
	public List<CandidatoHabilidadBlandaHelper> comparePuntuacionToRango() {

		this.candidatosHabilidadBlandaHelper = new CandidatoHabilidadBlandaHelper();
		this.candidatosHBHelper = new ArrayList<>();
		this.listaEmociones = new ArrayList<>();

		String emocionComparar = "";
		boolean bandera = false;

		//Obtención de listas
		this.listaHB = new ArrayList<>();
		//this.listaHB = this.HBServicio.listar(); //Listado de habilidades blandas almacenadas

		this.listaEmHB = new ArrayList<>();
		this.listaEmHB = this.emocionHabilidadesServicio.listar(); //Lista de emociones y habilidades blandas

		this.listaPuntuaciones = new ArrayList<>();
		this.listaPuntuaciones = this.puntuacionEmocionesServicio.listar(); //Lista de puntuación por candidato

		this.listaEmociones = this.emocionServicio.listar();//Obtención de emociones
		double rango_min = 0, rango_max = 0, rango_medio = 0, puntuacion_media = 0, puntuacion = 0;


		this.listaEmHB.sort( (a,b) -> Integer.compare(a.getHabilidadesBlandas().getId_habilidades_blandas(),b.getHabilidadesBlandas().getId_habilidades_blandas()) );

		String nombreHabilidad = listaEmHB.get(0).getHabilidadesBlandas().getNombre().toUpperCase();
		int reccorrido = 0;
		int sizeListEmociones = listaEmociones.size();
		int indexEmocion = 0;
		for (int i = 0; i < listaPuntuaciones.size(); i++) {

			bandera = true;
			reccorrido = 0;
			int j = 0;
			int sizeListEmHabilidades = listaEmHB.size();
			indexEmocion = 0;
			//Este ciclo for reccorre por cada habilidad blanda que hay almacenada
			do {

				if (indexEmocion == sizeListEmociones){
					indexEmocion = 0;
				}
				emocionComparar = listaEmociones.get(indexEmocion).getEmotion();
				indexEmocion++;
				//System.out.println("Emocion a comparar: :" + emocionComparar);
				rango_min =listaEmHB.get(j).getRango_min();
				rango_max =listaEmHB.get(j).getRango_max();

				
				//rango_medio = rango_medio + (rango_max - rango_min);

				switch (emocionComparar){
					case "NEUTRO":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_neutro();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max, "NEUTRO");
						reccorrido++;
						break;
					case "FELICIDAD":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_felicidad();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max, "FELICIDAD");
						reccorrido++;
						break;
					case "TRISTEZA":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_tristeza();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max, "TRISTEZA");
						reccorrido++;
						break;
					case "ENOJO":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_enojo();
						//puntuacion_media = puntuacion_media + puntuacion;

						bandera = estaDentroRango(puntuacion, rango_min, rango_max, "ENOJO");
						reccorrido++;
						break;
					case "MIEDO":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_miedo();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max, "MIEDO");
						reccorrido++;
						break;
					case "DESAGRADO":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_desagrado();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max, "DESAGRADO");
						reccorrido++;
						break;
					case "SORPRESA":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_sorpresa();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max,"SORPRESA");
						reccorrido++;
						break;
				}

				if (nombreHabilidad.equals(listaEmHB.get(j).getHabilidadesBlandas().getNombre().toUpperCase()) && bandera && ( reccorrido == ( sizeListEmociones))) {
					this.candidatosHabilidadBlandaHelper = new CandidatoHabilidadBlandaHelper();
					this.candidatosHabilidadBlandaHelper.setCandidato(listaPuntuaciones.get(i).getCandidato());
					this.candidatosHabilidadBlandaHelper.setHabilidadesBlandas(listaEmHB.get(j).getHabilidadesBlandas());
					this.candidatosHBHelper.add(this.candidatosHabilidadBlandaHelper);
				}
				if (reccorrido == sizeListEmociones) { reccorrido = 0; }
				nombreHabilidad = listaEmHB.get(j).getHabilidadesBlandas().getNombre().toUpperCase();
				j++;

				if (!bandera) {
					while ( ( (j < sizeListEmHabilidades) && listaEmHB.get(j - 1).getHabilidadesBlandas().getId_habilidades_blandas() == listaEmHB.get(j).getHabilidadesBlandas().getId_habilidades_blandas())
								){
						j++;
					}
					if ( j != sizeListEmHabilidades){
						nombreHabilidad = listaEmHB.get(j).getHabilidadesBlandas().getNombre().toUpperCase();
						bandera = true;
					}

				}

			}
			while (j < sizeListEmHabilidades);

		}

		return this.candidatosHBHelper;
	}
	public boolean estaDentroRango(double puntuacion, double minimo, double maximo, String emocion){
		boolean estaDentroRango = puntuacion >= minimo && puntuacion <= maximo;

		System.out.println( minimo + " - " + puntuacion + " - " + maximo);
		return estaDentroRango;

	}

}
