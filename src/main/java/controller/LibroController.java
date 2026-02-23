package controller;

import dao.LibroDAO;
import model.Libro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/LibroController")
public class LibroController extends HttpServlet {

    private LibroDAO libroDAO = new LibroDAO();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");

        if (action == null || action.trim().isEmpty()) {
            action = "listar";
        }

        switch (action) {
            case "listar":
                listarLibros(request, response);
                break;
            case "guardar":
                guardarLibro(request, response);
                break;
            case "eliminar":
                eliminarLibro(request, response);
                break;
            case "editar":
                mostrarFormularioEditar(request, response);
                break;
            case "actualizar":
                actualizarLibro(request, response);
                break;
            default:
                listarLibros(request, response);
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

    private void listarLibros(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Libro> listaLibros = libroDAO.listar();
        request.setAttribute("listaLibros", listaLibros);
        request.getRequestDispatcher("libros.jsp").forward(request, response);
    }

    private void guardarLibro(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Libro nuevoLibro = new Libro();
        nuevoLibro.setIsbn(request.getParameter("txtISBN"));
        nuevoLibro.setTitulo(request.getParameter("txtTitulo"));
        nuevoLibro.setAutor(request.getParameter("txtAutor"));
        nuevoLibro.setCategoria(request.getParameter("txtCategoria"));
        nuevoLibro.setEditorial(request.getParameter("txtEditorial"));
        nuevoLibro.setStock(Integer.parseInt(request.getParameter("txtStock")));
        nuevoLibro.setEstado(request.getParameter("txtEstado"));

        libroDAO.guardar(nuevoLibro);

        response.sendRedirect("LibroController?accion=listar");
    }

    private void eliminarLibro(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        libroDAO.eliminar(id);

        response.sendRedirect("LibroController?accion=listar");
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Libro libroEditar = libroDAO.obtenerPorId(id);

        request.setAttribute("libro", libroEditar);
        request.setAttribute("listaLibros", libroDAO.listar());
        request.getRequestDispatcher("libros.jsp").forward(request, response);
    }

    private void actualizarLibro(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("txtIdLibro"));

        Libro libro = libroDAO.obtenerPorId(id);
        libro.setIsbn(request.getParameter("txtISBN"));
        libro.setTitulo(request.getParameter("txtTitulo"));
        libro.setAutor(request.getParameter("txtAutor"));
        libro.setCategoria(request.getParameter("txtCategoria"));
        libro.setEditorial(request.getParameter("txtEditorial"));
        libro.setStock(Integer.parseInt(request.getParameter("txtStock")));
        libro.setEstado(request.getParameter("txtEstado"));

        libroDAO.actualizar(libro);

        response.sendRedirect("LibroController?accion=listar");
    }
}