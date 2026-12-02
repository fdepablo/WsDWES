package jackson;

import tools.jackson.databind.json.JsonMapper;

import beans.Persona;

public class _01_ObjetoAJsonJackson {
	public static void main(String[] args) {
		Persona p1 = new Persona();
		p1.setIdPersona(3);
		p1.setNombre("Harry");
		p1.setEdad(18);
		p1.setApellido("Potter");

		// Jackson escapa los valores y forma un JSON válido sin concatenar cadenas a mano.
		JsonMapper mapper = JsonMapper.builder().build();
		String json = mapper.writeValueAsString(p1);
		System.out.println(json);
	}
}
