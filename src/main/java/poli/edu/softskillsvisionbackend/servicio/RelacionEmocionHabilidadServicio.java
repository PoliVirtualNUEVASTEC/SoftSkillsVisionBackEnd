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

	private  CandidatoHabilidadBlandaHelper candidatosHabilidadBlandaHelper;
	private List<CandidatoHabilidadBlandaHelper> candidatosHBHelper;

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
		this.listaHB = this.HBServicio.listar(); //Listado de habilidades blandas almacenadas

		this.listaEmHB = new ArrayList<>();
		this.listaEmHB = this.emocionHabilidadesServicio.listar(); //Lista de emociones y habilidades blandas

		this.listaPuntuaciones = new ArrayList<>();
		this.listaPuntuaciones = this.puntuacionEmocionesServicio.listar(); //Lista de puntuación por candidato

		this.listaEmociones = this.emocionServicio.listar();//Obtención de emociones
		double rango_min = 0, rango_max = 0, rango_medio = 0, puntuacion_media = 0, puntuacion = 0;

		this.listaEmHB.sort( (a,b) -> Integer.compare(a.getHabilidadesBlandas().getId_habilidades_blandas(),b.getHabilidadesBlandas().getId_habilidades_blandas()) );

		String nombreHabilidad = listaEmHB.get(0).getHabilidadesBlandas().getNombre().toUpperCase();
		for (int i = 0; i < listaPuntuaciones.size(); i++) {

			bandera = false;
			for (int j = 0; j < listaEmHB.size(); j++) {

				emocionComparar = listaEmHB.get(j).getEmocion().getEmotion();
				//System.out.println("Emocion a comparar: :" + emocionComparar);
				rango_min =listaEmHB.get(j).getRango_min();
				rango_max =listaEmHB.get(j).getRango_max();
				
				//rango_medio = rango_medio + (rango_max - rango_min);

				switch (emocionComparar){
					case "NEUTRO":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_neutro();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max);

						break;
					case "FELICIDAD":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_felicidad();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max);
						break;
					case "TRISTEZA":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_tristeza();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max);
						
						break;
					case "ENOJO":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_enojo();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max);
						break;
					case "MIEDO":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_miedo();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max);
						break;
					case "DESAGRADO":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_desagrado();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max);
						break;
					case "SORPRESA":
						puntuacion = listaPuntuaciones.get(i).getPuntuacion_sorpresa();
						//puntuacion_media = puntuacion_media + puntuacion;
						bandera = estaDentroRango(puntuacion, rango_min, rango_max);
						break;
				}
				if (nombreHabilidad.equals(listaEmHB.get(j).getHabilidadesBlandas().getNombre().toUpperCase()) && bandera && ((j + 1) % listaEmociones.size() == 0)) {
					this.candidatosHabilidadBlandaHelper = new CandidatoHabilidadBlandaHelper();
					this.candidatosHabilidadBlandaHelper.setCandidato(listaPuntuaciones.get(i).getCandidato());
					this.candidatosHabilidadBlandaHelper.setHabilidadesBlandas(listaEmHB.get(j).getHabilidadesBlandas());
					this.candidatosHBHelper.add(this.candidatosHabilidadBlandaHelper);
				}

				nombreHabilidad = listaEmHB.get(j).getHabilidadesBlandas().getNombre();
			}


		}


		//System.out.println("--axlmcFjh--")



		return this.candidatosHBHelper;
	}
	public boolean estaDentroRango(double puntuacion, double minimo, double maximo){
		puntuacion = puntuacion;
		if (puntuacion >= minimo && puntuacion <= maximo) {
			return true;
		} else {
			return false;
		}
	}

}
