package test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/testdb")   // ⭐ ESTO ES CLAVE
public class TestDBServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            EntityManagerFactory emf =
                    Persistence.createEntityManagerFactory("bibliotecaPU");

            EntityManager em = emf.createEntityManager();

            response.getWriter().println("✅ CONEXION EXITOSA");

            em.close();
            emf.close();

        } catch (Exception e) {
            response.getWriter().println("❌ ERROR DE CONEXION");
            e.printStackTrace(response.getWriter());
        }
    }
}