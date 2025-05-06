package poli.edu.softskillsvisionbackend.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import poli.edu.softskillsvisionbackend.modelo.Emocion;
import poli.edu.softskillsvisionbackend.modelo.EmocionHelper;
import poli.edu.softskillsvisionbackend.repositorio.EmocionRepositorio;
import poli.edu.softskillsvisionbackend.servicio.interfaces.IEmocionServicio;

import javax.swing.text.html.parser.Entity;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class EmocionServicio implements IEmocionServicio {

	@Autowired
	EmocionRepositorio emocionRepositorio;
	private RestTemplate restTemplate = new RestTemplate();

	public EmocionServicio(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;

	}

	@Override
	public List<Emocion> listar() {
		return emocionRepositorio.findAll();
	}

	@Override
	public Emocion getEmocionPorId(int id_emocion) {
		return emocionRepositorio.findById(id_emocion).orElse(null);
	}

	@Override
	public Emocion saveEmocion(Emocion emocion) {
		return emocionRepositorio.save(emocion);
	}

	@Override
	public void deleteEmocion(int id_emocion) {
		emocionRepositorio.deleteById(id_emocion);
	}

	public List<EmocionHelper> getEmocion(String file_id, String url) {
		try {
			String encodedPath = URLEncoder.encode(file_id, StandardCharsets.UTF_8.toString());
			url = url + encodedPath;
			var rest = restTemplate.getForObject(url, EmocionHelper[].class);
			var list = Arrays.stream(rest).toList();

			return list;
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			return Collections.emptyList();
		}
	}
//https://drive.google.com/drive/folders/1hnSxOFj6bgEO3leGPIj-kD0lpc_JR3DW?usp=drive_link
	public String getFile_Id(String urlDrive) {
		String file_Id = "";
		String regex = "https://drive\\.google\\.com/drive/folders/([a-zA-Z0-9_-]+)";
		java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
		java.util.regex.Matcher matcher = pattern.matcher(urlDrive);

		if (matcher.find()) {
			urlDrive = matcher.group(1); // Devuelve el ID de la carpeta
			return urlDrive;
		} else {
			return null; // No se encontró un ID válido
		}
		//return file_Id;
	}
}
