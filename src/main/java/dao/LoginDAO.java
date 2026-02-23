package dao;

import jakarta.persistence.*;
import model.Login;
import java.sql.Timestamp;
import java.util.List;

public class LoginDAO {

    private static final EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("bibliotecaPU");

    // VALIDAR USUARIO
    public Login validarUsuario(String usuario, String password) {
        EntityManager em = emf.createEntityManager();

        try {
            TypedQuery<Login> query = em.createQuery(
                "SELECT l FROM Login l WHERE l.usuario = :usuario AND l.password = :password AND l.estado = 'Activo'",
                Login.class
            );

            query.setParameter("usuario", usuario);
            query.setParameter("password", password);

            List<Login> resultados = query.getResultList();

            if (!resultados.isEmpty()) {
                Login login = resultados.get(0);

                // actualizar último acceso
                actualizarUltimoAcceso(login.getIdLogin());

                return login;
            }

        } finally {
            em.close();
        }

        return null;
    }

    // ACTUALIZAR ÚLTIMO ACCESO
    private void actualizarUltimoAcceso(int idLogin) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        Login login = em.find(Login.class, idLogin);
        if (login != null) {
            login.setUltimoAcceso(new Timestamp(System.currentTimeMillis()));
        }

        em.getTransaction().commit();
        em.close();
    }

    // REGISTRAR USUARIO
    public boolean registrarUsuario(Login login) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        try {
            em.persist(login);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            return false;
        } finally {
            em.close();
        }
    }

    // VERIFICAR SI USUARIO EXISTE
    public boolean usuarioExiste(String usuario) {
        EntityManager em = emf.createEntityManager();

        try {
            Long total = em.createQuery(
                "SELECT COUNT(l) FROM Login l WHERE l.usuario = :usuario",
                Long.class
            )
            .setParameter("usuario", usuario)
            .getSingleResult();

            return total > 0;

        } finally {
            em.close();
        }
    }
}