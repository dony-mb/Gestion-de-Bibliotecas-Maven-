package controller;

import dao.LoginDAO;
import model.Login;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {

    private LoginDAO loginDAO = new LoginDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        response.sendRedirect("login.jsp?mensaje=logout");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String accion = request.getParameter("accion");

        if ("registro".equals(accion)) {
            procesarRegistro(request, response);
        } else {
            procesarLogin(request, response);
        }
    }

    private void procesarLogin(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String usuario = request.getParameter("txtUsuarioLogin");
        String password = request.getParameter("txtPasswordLogin");

        if (usuario == null || password == null ||
            usuario.isEmpty() || password.isEmpty()) {

            response.sendRedirect("login.jsp?error=1");
            return;
        }

        Login usuarioValidado = loginDAO.validarUsuario(usuario, password);

        if (usuarioValidado != null) {

            HttpSession session = request.getSession(true);
            session.setAttribute("id_login", usuarioValidado.getIdLogin());
            session.setAttribute("usuario_login", usuarioValidado.getUsuario());
            session.setAttribute("autenticado", true);

            response.sendRedirect("PrestamoController?accion=listar");

        } else {
            response.sendRedirect("login.jsp?error=1");
        }
    }

    private void procesarRegistro(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (usuario == null || password == null || confirmPassword == null ||
            usuario.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {

            response.sendRedirect("registro.jsp?error=1");
            return;
        }

        if (!password.equals(confirmPassword)) {
            response.sendRedirect("registro.jsp?error=2");
            return;
        }

        if (loginDAO.usuarioExiste(usuario)) {
            response.sendRedirect("registro.jsp?error=4");
            return;
        }

        Login nuevo = new Login();
        nuevo.setUsuario(usuario);
        nuevo.setPassword(password);
        

        loginDAO.registrarUsuario(nuevo);

        response.sendRedirect("login.jsp?mensaje=registro");
    }
}