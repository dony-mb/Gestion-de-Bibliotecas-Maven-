package util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Utilidad para gestionar el EntityManager de JPA
 * Patrón Singleton para el EntityManagerFactory
 */
public class EntityManagerUtil {

    private static EntityManagerFactory entityManagerFactory;

    static {
        try {
            // El nombre "BibliotecaPU" debe coincidir con el persistence-unit en persistence.xml
            entityManagerFactory = Persistence.createEntityManagerFactory("BibliotecaPU");
            System.out.println(">>> EntityManagerFactory inicializado correctamente");
        } catch (Exception e) {
            System.err.println(">>> ERROR al inicializar EntityManagerFactory: " + e.getMessage());
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }

    /**
     * Obtiene una nueva instancia de EntityManager
     * @return EntityManager
     */
    public static EntityManager getEntityManager() {
        if (entityManagerFactory == null || !entityManagerFactory.isOpen()) {
            throw new IllegalStateException("EntityManagerFactory no está disponible");
        }
        return entityManagerFactory.createEntityManager();
    }

    /**
     * Cierra el EntityManagerFactory (llamar al finalizar la aplicación)
     */
    public static void close() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
            System.out.println(">>> EntityManagerFactory cerrado");
        }
    }

    /**
     * Verifica si el EntityManagerFactory está abierto
     * @return true si está abierto
     */
    public static boolean isOpen() {
        return entityManagerFactory != null && entityManagerFactory.isOpen();
    }
}