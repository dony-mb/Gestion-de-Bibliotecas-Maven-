package dao;

import jakarta.persistence.*;
import model.Prestamo;
import java.util.List;

public class PrestamoDAO {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("bibliotecaPU");

    public List<Prestamo> listar() {
        EntityManager em = emf.createEntityManager();
        List<Prestamo> lista = em.createQuery(
                "SELECT p FROM Prestamo p", Prestamo.class)
                .getResultList();
        em.close();
        return lista;
    }

    public void guardar(Prestamo prestamo) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(prestamo);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public Prestamo obtenerPorId(int id) {
        EntityManager em = emf.createEntityManager();
        Prestamo prestamo = em.find(Prestamo.class, id);
        em.close();
        return prestamo;
    }

    public void actualizar(Prestamo prestamo) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.merge(prestamo);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}