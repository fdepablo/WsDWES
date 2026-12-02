package jackson;

import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.core.type.TypeReference;

import beans.Persona;

public class _04_FicheroJsonAListaObjetosJackson {
	public static void main(String[] args) {
		Path fichero = Path.of("simpson.json");

		try {
			String json = Files.readString(fichero, StandardCharsets.UTF_8);
			JsonMapper mapper = JsonMapper.builder().build();
			List<Persona> grupoPersonas = mapper.readValue(json, new TypeReference<List<Persona>>() {});
			if (grupoPersonas == null) {
				System.err.println("El fichero no contiene una lista de personas.");
				return;
			}
			for(Persona p : grupoPersonas) {
				System.out.println(p);
			}
		} catch (IOException | JacksonException e) {
			System.err.println("No se pudo leer el fichero: " + e.getMessage());
		}
	}
}
