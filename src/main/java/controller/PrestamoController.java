package controller;

import dao.PrestamoDAO;
import dao.UsuarioDAO;
import dao.LibroDAO;

import model.Prestamo;
import model.Usuario;
import model.Libro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/PrestamoController")
public class PrestamoController extends HttpServlet {

    private PrestamoDAO prestamoDAO = new PrestamoDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private LibroDAO libroDAO = new LibroDAO();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");

        if (action == null || action.isEmpty()) {
            action = "listar";
        }

        switch (action) {
            case "listar":
                listarPrestamos(request, response);
                break;
            case "guardar":
                guardarPrestamo(request, response);
                break;
            case "devolver":
                devolverPrestamo(request, response);
                break;
            default:
                listarPrestamos(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    private void listarPrestamos(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Prestamo> listaPrestamos = prestamoDAO.listar();
        List<Usuario> listaUsuarios = usuarioDAO.obtenerTodosLosUsuarios();
        List<Libro> listaLibros = libroDAO.listar();

        request.setAttribute("listaPrestamos", listaPrestamos);
        request.setAttribute("listaUsuarios", listaUsuarios);
        request.setAttribute("listaLibros", listaLibros);

        request.getRequestDispatcher("prestamos.jsp").forward(request, response);
    }

    private void guardarPrestamo(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int idUsuario = Integer.parseInt(request.getParameter("txtIdUsuario"));
        int idLibro = Integer.parseInt(request.getParameter("txtIdLibro"));

        LocalDate fechaPrestamo = LocalDate.parse(request.getParameter("txtFechaPrestamo"));
        LocalDate fechaDevolucion = LocalDate.parse(request.getParameter("txtFechaDevolucion"));

        Usuario usuario = usuarioDAO.obtenerUsuarioPorId(idUsuario);
        Libro libro = libroDAO.obtenerPorId(idLibro);

        Prestamo nuevo = new Prestamo();
        nuevo.setUsuario(usuario);
        nuevo.setLibro(libro);
        nuevo.setFechaPrestamo(fechaPrestamo);
        nuevo.setFechaDevolucion(fechaDevolucion);
        nuevo.setEstado("Activo");

        prestamoDAO.guardar(nuevo);

        response.sendRedirect("PrestamoController?accion=listar");
    }

    private void devolverPrestamo(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Prestamo prestamo = prestamoDAO.obtenerPorId(id);
        prestamo.setEstado("DEVUELTO");
        prestamo.setFechaDevolucion(LocalDate.now());

        prestamoDAO.actualizar(prestamo);

        response.sendRedirect("PrestamoController?accion=listar");
    }
}