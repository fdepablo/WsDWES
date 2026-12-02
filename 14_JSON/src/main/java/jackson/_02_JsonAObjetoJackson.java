package jackson;

import tools.jackson.databind.json.JsonMapper;

import beans.Persona;

public class _02_JsonAObjetoJackson {
	public static void main(String[] args) {
		String personaJson = "{\"idPersona\":5,\"nombre\":\"Montgomery\",\"apellido\":\"Burns\",\"edad\":80}";

		// Jackson relaciona las claves del JSON con los atributos de Persona.
		JsonMapper mapper = JsonMapper.builder().build();
		Persona persona = mapper.readValue(personaJson, Persona.class);
		System.out.println(persona);
	}
}
