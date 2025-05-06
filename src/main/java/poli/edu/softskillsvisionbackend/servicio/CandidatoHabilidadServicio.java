package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import poli.edu.softskillsvisionbackend.modelo.*;
import poli.edu.softskillsvisionbackend.repositorio.CandidatoHabilidadRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.ICandidatoHabilidadServicio;

import java.util.ArrayList;
import java.util.List;

@Service
public class CandidatoHabilidadServicio implements ICandidatoHabilidadServicio {

	@Autowired
	CandidatoHabilidadRepositorio candidatoHabilidadRepositorio;

	private CandidatoServicio candidatoServicio;
	private HabilidadesBlandasServicio habilidadesBlandasServicio;
	//Lista de puntuación de emociones
	private List<PuntuacionEmociones> listaPuntuaciones;
	private PuntuacionEmocionesServicio puntuacionEmocionesServicio;

	//Lista de habilidades
	private List<HabilidadesBlandas> listaHB;

	//Private
	List<Emocion> listaEmociones = new ArrayList<>();
	EmocionServicio emocionServicio;

	//Lista de relación emociones - habilidades blandas
	private List<EmocionHabilidadesBlandas> listaEmHB;
	private EmocionHabilidadesBlandasServicio emocionHabilidadesServicio;

	private List<CandidatoHabilidadBlandaHelper> candidatosHBHelper;
	private HabilidadesBlandas habilidadesBlandas;

	private CandidatoHabilidad candidatoHabilidad;


	private Candidato candidato;

	public CandidatoHabilidadServicio(PuntuacionEmocionesServicio puntuacionEmocionesServicio,
									  HabilidadesBlandasServicio habilidadesBlandasServicio,
									  EmocionHabilidadesBlandasServicio emocionHabilidadesServicio,
									  EmocionServicio emocionServicio,
									  CandidatoServicio candidatoServicio
	) {

		this.puntuacionEmocionesServicio = puntuacionEmocionesServicio;
		this.habilidadesBlandasServicio = habilidadesBlandasServicio;
		this.emocionHabilidadesServicio = emocionHabilidadesServicio;
		this.emocionServicio = emocionServicio;

		this.candidatoServicio = candidatoServicio;

	}

	public void comparePuntuacionToRango() {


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


		this.listaEmHB.sort((a, b) -> Integer.compare(a.getHabilidadesBlandas().getId_habilidades_blandas(), b.getHabilidadesBlandas().getId_habilidades_blandas()));

		String nombreHabilidad = listaEmHB.getFirst().getHabilidadesBlandas().getNombre().toUpperCase();
		int reccorrido = 0;
		int sizeListEmociones = listaEmociones.size();
		int indexEmocion = 0;


		//Ciclo for para recorrer la lista de puntuaciones por cada usuario
		for (int i = 0; i < listaPuntuaciones.size(); i++) {

			this.candidatoHabilidad = new CandidatoHabilidad();
			this.candidato = new Candidato();

			bandera = true;
			reccorrido = 0;
			int j = 0;
			int sizeListEmHabilidades = listaEmHB.size();
			indexEmocion = 0;
			//Este ciclo for reccorre por cada habilidad blanda que hay almacenada
			do {
				this.habilidadesBlandas = new HabilidadesBlandas();

				if (indexEmocion == sizeListEmociones) {
					indexEmocion = 0;
				}
				emocionComparar = listaEmociones.get(indexEmocion).getEmotion();
				indexEmocion++;
				//System.out.println("Emocion a comparar: :" + emocionComparar);
				rango_min = listaEmHB.get(j).getRango_min();
				rango_max = listaEmHB.get(j).getRango_max();


				//rango_medio = rango_medio + (rango_max - rango_min);

				switch (emocionComparar) {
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
						bandera = estaDentroRango(puntuacion, rango_min, rango_max, "SORPRESA");
						reccorrido++;
						break;
				}

				//Se valida si hay un cambio de habilidad blanda para comparar las puntuaciones de cada candidato con rango puntuación de cada emoción por cada habilidad
				if (nombreHabilidad.equals(listaEmHB.get(j).getHabilidadesBlandas().getNombre().toUpperCase()) && bandera && (reccorrido == (sizeListEmociones))) {

					int id_aux;
					this.candidato = listaPuntuaciones.get(i).getCandidato();
					id_aux = candidato.getId_candidato();

					Candidato candidato1 = candidatoServicio.getCandidatoPorId(id_aux);

					if (candidato1 != null) {
						candidato.setId_candidato(id_aux);
					}

					HabilidadesBlandas habilidadesBlandas1 = new HabilidadesBlandas();
					id_aux = listaEmHB.get(j).getHabilidadesBlandas().getId_habilidades_blandas();
					habilidadesBlandas1 = habilidadesBlandasServicio.getHabilidadesBlandasPorId(id_aux);

					if (habilidadesBlandas1 != null) {
						habilidadesBlandas1.setId_habilidades_blandas(id_aux);
					}

					this.habilidadesBlandas = listaEmHB.get(j).getHabilidadesBlandas();
					this.candidatoHabilidad.setCandidato(candidato);
					this.candidatoHabilidad.setHabilidad(habilidadesBlandas);

					saveCandidatoHabilidad(candidatoHabilidad);


				}
				if (reccorrido == sizeListEmociones) {
					reccorrido = 0;
				}
				nombreHabilidad = listaEmHB.get(j).getHabilidadesBlandas().getNombre().toUpperCase();
				j++;

				if (!bandera) {
					while (((j < sizeListEmHabilidades) && listaEmHB.get(j - 1).getHabilidadesBlandas().getId_habilidades_blandas() == listaEmHB.get(j).getHabilidadesBlandas().getId_habilidades_blandas())
					) {
						j++;
					}
					if (j != sizeListEmHabilidades) {
						nombreHabilidad = listaEmHB.get(j).getHabilidadesBlandas().getNombre().toUpperCase();
						bandera = true;
					}

				}

			}
			while (j < sizeListEmHabilidades);

		}
	}

	/*public List<CandidatoHabilidadBlandaHelper> listarCandidatosConhabilidades(){
		List<CandidatoHabilidadBlandaHelper> listaCandidatoHabilidadBlandaHelper = new ArrayList<>();
		List<CandidatoHabilidad> listaCandHab = new ArrayList<>();
		List<HabilidadesBlandas> listHab = new ArrayList<>();
		HabilidadesBlandas blandas = new HabilidadesBlandas();

		listaCandHab = listarOrdenIdCandidato();
		CandidatoHabilidadBlandaHelper candidatoHabilidadBlandaHelper = new CandidatoHabilidadBlandaHelper();
		int id_cand = -1;
		int id_aux = -1;
		Candidato can = new Candidato();

		id_cand = listaCandHab.getFirst().getCandidato().getId_candidato();
		can = candidatoServicio.getCandidatoPorId(id_cand);
		candidatoHabilidadBlandaHelper.setCandidato(can);

		for (int i = 0; i < listaCandHab.size(); i++) {

			if(listaCandHab.get(i).getCandidato().getId_candidato() != id_cand){
				can = new Candidato();
				can = candidatoServicio.getCandidatoPorId(id_cand);
				id_cand = listaCandHab.get(i).getCandidato().getId_candidato();
				candidatoHabilidadBlandaHelper.setCandidato(can);
				blandas = new HabilidadesBlandas();
				blandas = listaCandHab.get(i).getHabilidad();
				listHab.add(blandas);
				candidatoHabilidadBlandaHelper.setHabilidadesBlandas(listHab);


			}else {
				blandas  = new HabilidadesBlandas();
				blandas = listaCandHab.get(i).getHabilidad();
				listHab.add(blandas);
				candidatoHabilidadBlandaHelper.setHabilidadesBlandas(listHab);
			}


			listaCandidatoHabilidadBlandaHelper.add(candidatoHabilidadBlandaHelper);
		}
		return listaCandidatoHabilidadBlandaHelper;
	}*/

	public List<CandidatoHabilidadBlandaHelper> listarCandidatosConhabilidades() {
		List<CandidatoHabilidadBlandaHelper> listaResultado = new ArrayList<>();
		List<CandidatoHabilidad> listaCandHab = listarOrdenIdCandidato(); // Asumimos que esto devuelve la lista ordenada por ID de candidato

		if (listaCandHab.isEmpty()) {
			return listaResultado; // No hay nada que procesar
		}

		CandidatoHabilidadBlandaHelper helperActual = null;
		List<HabilidadesBlandas> habilidadesDelCandidatoActual = null;
		int idCandidatoAnterior = -1;

		for (CandidatoHabilidad relacion : listaCandHab) {
			int idCandidatoActual = relacion.getCandidato().getId_candidato();

			// Si es un nuevo candidato (o el primero de la lista)
			if (idCandidatoActual != idCandidatoAnterior) {
				// Si ya estábamos procesando un candidato, guardamos su helper
				if (helperActual != null) {
					helperActual.setHabilidadesBlandas(habilidadesDelCandidatoActual);
					listaResultado.add(helperActual);
				}

				// Preparamos para el nuevo candidato
				helperActual = new CandidatoHabilidadBlandaHelper();
				habilidadesDelCandidatoActual = new ArrayList<>();

				// Es buena práctica obtener el objeto Candidato completo si es necesario
				// y si el que viene en 'relacion.getCandidato()' no está completamente cargado.
				Candidato candidatoCompleto = candidatoServicio.getCandidatoPorId(idCandidatoActual);
				helperActual.setCandidato(candidatoCompleto != null ? candidatoCompleto : relacion.getCandidato());

				idCandidatoAnterior = idCandidatoActual;
			}

			// Añadimos la habilidad al candidato actual
			// Es importante asegurarse de que 'habilidadesDelCandidatoActual' no sea null aquí
			if (habilidadesDelCandidatoActual != null) {
				// Opcional: Evitar duplicados si una misma habilidad pudiera aparecer múltiples veces para un candidato en listaCandHab
				if (!habilidadesDelCandidatoActual.contains(relacion.getHabilidad())) {
					habilidadesDelCandidatoActual.add(relacion.getHabilidad());
				}
			}
		}

		// No olvides añadir el último helper procesado
		if (helperActual != null && habilidadesDelCandidatoActual != null) {
			helperActual.setHabilidadesBlandas(habilidadesDelCandidatoActual);
			listaResultado.add(helperActual);
		}

		return listaResultado;
	}

	public boolean estaDentroRango(double puntuacion, double minimo, double maximo, String emocion){
		boolean estaDentroRango = puntuacion >= minimo && puntuacion <= maximo;

		System.out.println( minimo + " - " + puntuacion + " - " + maximo);
		return estaDentroRango;

	}

	@Override
	public List<CandidatoHabilidad> listar() {
		return this.candidatoHabilidadRepositorio.findAll();
	}

	@Override
	public CandidatoHabilidad getCandidatoHabilidadPorId(int id_candidato_habilidad) {
		return this.candidatoHabilidadRepositorio.findById(id_candidato_habilidad).orElse(null);
	}

	@Override
	public CandidatoHabilidad saveCandidatoHabilidad(CandidatoHabilidad candidatoHabilidad) {
		return this.candidatoHabilidadRepositorio.save(candidatoHabilidad);
	}

	@Override
	public void deleteCandidatoHabilidad(int id_candidato_habilidad) {
		this.candidatoHabilidadRepositorio.deleteById(id_candidato_habilidad);
	}

	@Override
	public List<CandidatoHabilidad> listarOrdenIdCandidato() {
		Candidato candidato = new Candidato();
		List<CandidatoHabilidad> lista = this.candidatoHabilidadRepositorio.findAll();
		if (!lista.isEmpty()) {
			candidato = lista.getFirst().getCandidato();
		}

		return this.candidatoHabilidadRepositorio.findAllByCandidatoOrderByCandidatoAsc(candidato);
	}
	public Page<CandidatoHabilidadBlandaHelper> listarPageable(Pageable pageable) {

		List<CandidatoHabilidadBlandaHelper> listaCandHab = new ArrayList<>();
		RelacionEmocionHabilidadServicio r = new RelacionEmocionHabilidadServicio();
		listaCandHab = listarCandidatosConhabilidades();

		int start = Math.min((int) pageable.getOffset(), listaCandHab.size());
		int end = Math.min(start + pageable.getPageSize(), listaCandHab.size());

		listaCandHab = listaCandHab.subList(start, end);
		List<CandidatoHabilidadBlandaHelper> sublista = listaCandHab.subList(start, end);
		var pageCandidatosHab = new PageImpl<>(sublista,pageable,listaCandHab.size());
		return pageCandidatosHab;
	}
}
