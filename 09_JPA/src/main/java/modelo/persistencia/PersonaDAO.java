package modelo.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import modelo.entidad.Persona;

import java.util.List;

/** Encapsula el acceso a los datos de Persona mediante JPA. */
public class PersonaDAO {
    private final EntityManagerFactory factoria = Persistence.createEntityManagerFactory("PersonasJPA");

    /** Cada operación abre su propio EntityManager a partir de la factoría compartida. */
    public List<Persona> listar() {
        try (EntityManager gestor = factoria.createEntityManager()) {
            EntityTransaction transaccion = gestor.getTransaction();
            try {
                transaccion.begin();
                List<Persona> personas = gestor.createQuery(
                        "select p from Persona p order by p.id", Persona.class).getResultList();
                transaccion.commit();
                return personas;
            } finally {
                if (transaccion.isActive()) transaccion.rollback();
            }
        }
    }

    public Persona buscar(long id) {
        try (EntityManager gestor = factoria.createEntityManager()) {
            EntityTransaction transaccion = gestor.getTransaction();
            try {
                transaccion.begin();
                Persona persona = gestor.find(Persona.class, id);
                transaccion.commit();
                return persona;
            } finally {
                if (transaccion.isActive()) transaccion.rollback();
            }
        }
    }

    /** Guarda una persona nueva dentro de una transacción. */
    public void crear(String nombre, int edad, double peso) {
        try (EntityManager gestor = factoria.createEntityManager()) {
            EntityTransaction transaccion = gestor.getTransaction();
            try {
                transaccion.begin();
                gestor.persist(new Persona(nombre, edad, peso));
                transaccion.commit();
            } finally {
                if (transaccion.isActive()) transaccion.rollback();
            }
        }
    }

    /** Modifica la entidad gestionada: el commit sincroniza los cambios. */
    public boolean actualizar(long id, String nombre, int edad, double peso) {
        try (EntityManager gestor = factoria.createEntityManager()) {
            EntityTransaction transaccion = gestor.getTransaction();
            try {
                transaccion.begin();
                Persona persona = gestor.find(Persona.class, id);
                if (persona == null) {
                    transaccion.rollback();
                    return false;
                }
                persona.setNombre(nombre);
                persona.setEdad(edad);
                persona.setPeso(peso);
                transaccion.commit();
                return true;
            } finally {
                if (transaccion.isActive()) transaccion.rollback();
            }
        }
    }

    /** remove requiere la entidad gestionada obtenida con find. */
    public boolean eliminar(long id) {
        try (EntityManager gestor = factoria.createEntityManager()) {
            EntityTransaction transaccion = gestor.getTransaction();
            try {
                transaccion.begin();
                Persona persona = gestor.find(Persona.class, id);
                if (persona == null) {
                    transaccion.rollback();
                    return false;
                }
                gestor.remove(persona);
                transaccion.commit();
                return true;
            } finally {
                if (transaccion.isActive()) transaccion.rollback();
            }
        }
    }

    /** Cierra la factoría cuando el servlet llama a este método desde destroy(). */
    public void close() {
        factoria.close();
    }
}
