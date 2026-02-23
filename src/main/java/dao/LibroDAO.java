package dao;

import jakarta.persistence.*;
import model.Libro;
import java.util.List;

public class LibroDAO {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("bibliotecaPU");

    public void guardar(Libro libro) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(libro);
        em.getTransaction().commit();
        em.close();
    }

    public List<Libro> listar() {
        EntityManager em = emf.createEntityManager();
        List<Libro> lista = em.createQuery(
                "SELECT l FROM Libro l", Libro.class)
                .getResultList();
        em.close();
        return lista;
    }

    public Libro obtenerPorId(int id) {
        EntityManager em = emf.createEntityManager();
        Libro libro = em.find(Libro.class, id);
        em.close();
        return libro;
    }

    public void actualizar(Libro libro) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(libro);
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Libro libro = em.find(Libro.class, id);
        if (libro != null) {
            em.remove(libro);
        }
        em.getTransaction().commit();
        em.close();
    }
}