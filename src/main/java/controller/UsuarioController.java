package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.UsuarioDAO; 
import model.Usuario;

import java.util.List;

/**
 * Controlador para gestionar las operaciones CRUD de usuarios usando JPA
 * Maneja las peticiones HTTP y coordina entre la vista y el modelo
 */
@WebServlet("/UsuarioController")
public class UsuarioController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        // Inicializar el DAO
        usuarioDAO = new UsuarioDAO();
        System.out.println(">>> UsuarioController inicializado");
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

    /**
     * Procesa todas las peticiones y las dirige según la acción solicitada
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Configurar encoding para caracteres especiales
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // Evitar cache del navegador
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        // Obtener la acción a realizar
        String action = request.getParameter("accion");

        if (action == null || action.trim().isEmpty()) {
            action = "listar";
        }

        System.out.println(">>> Acción solicitada: " + action);

        try {
            switch (action) {
                case "listar":
                    listarUsuarios(request, response);
                    break;
                case "guardar":
                    guardarUsuario(request, response);
                    break;
                case "eliminar":
                    eliminarUsuario(request, response);
                    break;
                case "editar":
                    mostrarFormularioEditar(request, response);
                    break;
                case "actualizar":
                    actualizarUsuario(request, response);
                    break;
                default:
                    listarUsuarios(request, response);
                    break;
            }
        } catch (Exception e) {
            System.err.println(">>> ERROR en processRequest: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error al procesar la solicitud: " + e.getMessage());
        }
    }

    /**
     * Lista todos los usuarios y los muestra en la vista
     */
    private void listarUsuarios(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println(">>> Listando usuarios...");
        
        try {
            List<Usuario> listaUsuarios = usuarioDAO.obtenerTodosLosUsuarios();
            System.out.println(">>> Total usuarios obtenidos: " + listaUsuarios.size());
            
            request.setAttribute("listaUsuarios", listaUsuarios);
            request.getRequestDispatcher("usuarios.jsp").forward(request, response);
            
        } catch (Exception e) {
            System.err.println(">>> ERROR al listar usuarios: " + e.getMessage());
            e.printStackTrace();
            throw new ServletException("Error al listar usuarios", e);
        }
    }

    /**
     * Guarda un nuevo usuario en la base de datos
     */
    private void guardarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        System.out.println(">>> Guardando nuevo usuario...");
        
        try {
            // Obtener los parámetros del formulario
            String nombre = request.getParameter("txtNombre");
            String apellidos = request.getParameter("txtApellidos");
            String dniStr = request.getParameter("txtDni");
            String email = request.getParameter("txtEmail");
            String telefonoStr = request.getParameter("txtTelefono");
            String rol = request.getParameter("txtRol");
            String prestamosStr = request.getParameter("txtPrestamos");
            String estado = request.getParameter("txtEstado");

            // Validaciones básicas
            if (nombre == null || nombre.trim().isEmpty()) {
                System.err.println(">>> ERROR: Nombre vacío");
                response.sendRedirect("UsuarioController?accion=listar&error=nombre_vacio");
                return;
            }

            if (apellidos == null || apellidos.trim().isEmpty()) {
                System.err.println(">>> ERROR: Apellidos vacíos");
                response.sendRedirect("UsuarioController?accion=listar&error=apellidos_vacios");
                return;
            }

            if (email == null || email.trim().isEmpty()) {
                System.err.println(">>> ERROR: Email vacío");
                response.sendRedirect("UsuarioController?accion=listar&error=email_vacio");
                return;
            }

            // Validar formato de email
            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                System.err.println(">>> ERROR: Formato de email inválido");
                response.sendRedirect("UsuarioController?accion=listar&error=email_invalido");
                return;
            }

            // Parsear números
            int dni = 0;
            int telefono = 0;
            int prestamos = 0;

            try {
                dni = Integer.parseInt(dniStr);
                telefono = Integer.parseInt(telefonoStr);
                prestamos = Integer.parseInt(prestamosStr);
            } catch (NumberFormatException e) {
                System.err.println(">>> ERROR: Formato de número inválido");
                response.sendRedirect("UsuarioController?accion=listar&error=formato_invalido");
                return;
            }

            // Validar DNI (8 dígitos en Perú)
            if (dni < 10000000 || dni > 99999999) {
                System.err.println(">>> ERROR: DNI debe tener 8 dígitos");
                response.sendRedirect("UsuarioController?accion=listar&error=dni_invalido");
                return;
            }

            // Verificar si ya existe el DNI
            if (usuarioDAO.existeUsuarioPorDni(dni)) {
                System.err.println(">>> ERROR: DNI ya existe - " + dni);
                response.sendRedirect("UsuarioController?accion=listar&error=dni_duplicado");
                return;
            }

            // Verificar si ya existe el email
            if (usuarioDAO.existeUsuarioPorEmail(email)) {
                System.err.println(">>> ERROR: Email ya existe - " + email);
                response.sendRedirect("UsuarioController?accion=listar&error=email_duplicado");
                return;
            }

            // Crear el objeto Usuario
            Usuario nuevoUsuario = new Usuario();
            nuevoUsuario.setNombre(nombre.trim());
            nuevoUsuario.setApellidos(apellidos.trim());
            nuevoUsuario.setDni(dni);
            nuevoUsuario.setEmail(email.trim().toLowerCase());
            nuevoUsuario.setTelefono(telefono);
            nuevoUsuario.setRol(rol);
            nuevoUsuario.setPrestamos(prestamos);
            nuevoUsuario.setEstado(estado);

            // Guardar en la base de datos usando el DAO
            boolean guardado = usuarioDAO.crearUsuario(nuevoUsuario);

            if (guardado) {
                System.out.println(">>> Usuario guardado exitosamente - ID: " + nuevoUsuario.getIdUsuario());
                response.sendRedirect("UsuarioController?accion=listar&mensaje=guardado");
            } else {
                System.err.println(">>> ERROR: No se pudo guardar el usuario");
                response.sendRedirect("UsuarioController?accion=listar&error=guardar");
            }

        } catch (Exception e) {
            System.err.println(">>> ERROR al guardar usuario: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("UsuarioController?accion=listar&error=guardar");
        }
    }

    /**
     * Elimina un usuario de la base de datos
     */
    private void eliminarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        System.out.println(">>> Eliminando usuario...");
        
        try {
            String idStr = request.getParameter("id");
            
            if (idStr == null || idStr.trim().isEmpty()) {
                System.err.println(">>> ERROR: ID no proporcionado");
                response.sendRedirect("UsuarioController?accion=listar&error=id_no_proporcionado");
                return;
            }

            int id = Integer.parseInt(idStr);
            System.out.println(">>> ID del usuario a eliminar: " + id);

            // Verificar si el usuario existe
            Usuario usuario = usuarioDAO.obtenerUsuarioPorId(id);
            if (usuario == null) {
                System.err.println(">>> ERROR: Usuario no encontrado - ID: " + id);
                response.sendRedirect("UsuarioController?accion=listar&error=usuario_no_encontrado");
                return;
            }

            // Verificar si el usuario tiene préstamos activos
            if (usuario.getPrestamos() > 0) {
                System.err.println(">>> ERROR: Usuario tiene préstamos activos - ID: " + id);
                response.sendRedirect("UsuarioController?accion=listar&error=tiene_prestamos");
                return;
            }

            // Eliminar el usuario usando el DAO
            boolean eliminado = usuarioDAO.eliminarUsuario(id);

            if (eliminado) {
                System.out.println(">>> Usuario eliminado exitosamente - ID: " + id);
                response.sendRedirect("UsuarioController?accion=listar&mensaje=eliminado");
            } else {
                System.err.println(">>> ERROR: No se pudo eliminar el usuario - ID: " + id);
                response.sendRedirect("UsuarioController?accion=listar&error=eliminar");
            }

        } catch (NumberFormatException e) {
            System.err.println(">>> ERROR: ID inválido - " + e.getMessage());
            response.sendRedirect("UsuarioController?accion=listar&error=id_invalido");
        } catch (Exception e) {
            System.err.println(">>> ERROR al eliminar usuario: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("UsuarioController?accion=listar&error=eliminar");
        }
    }

    /**
     * Carga los datos de un usuario para mostrarlos en el formulario de edición
     */
    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println(">>> Cargando usuario para editar...");
        
        try {
            String idStr = request.getParameter("id");
            
            if (idStr == null || idStr.trim().isEmpty()) {
                System.err.println(">>> ERROR: ID no proporcionado");
                response.sendRedirect("UsuarioController?accion=listar&error=id_no_proporcionado");
                return;
            }

            int id = Integer.parseInt(idStr);
            System.out.println(">>> ID del usuario a editar: " + id);

            // Obtener el usuario por ID usando el DAO
            Usuario usuarioEditar = usuarioDAO.obtenerUsuarioPorId(id);

            if (usuarioEditar != null) {
                System.out.println(">>> Usuario encontrado: " + usuarioEditar.getNombre() + " " + usuarioEditar.getApellidos());
            } else {
                System.err.println(">>> ERROR: Usuario no encontrado - ID: " + id);
                response.sendRedirect("UsuarioController?accion=listar&error=usuario_no_encontrado");
                return;
            }

            // Obtener también la lista completa para mostrarla en la vista
            List<Usuario> listaUsuarios = usuarioDAO.obtenerTodosLosUsuarios();

            // Enviar datos a la vista
            request.setAttribute("listaUsuarios", listaUsuarios);
            request.setAttribute("usuario", usuarioEditar);
            request.getRequestDispatcher("usuarios.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            System.err.println(">>> ERROR: ID inválido - " + e.getMessage());
            response.sendRedirect("UsuarioController?accion=listar&error=id_invalido");
        } catch (Exception e) {
            System.err.println(">>> ERROR al cargar usuario para editar: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("UsuarioController?accion=listar&error=editar");
        }
    }

    /**
     * Actualiza los datos de un usuario existente
     */
    private void actualizarUsuario(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        System.out.println(">>> Actualizando usuario...");
        
        try {
            // Obtener los parámetros del formulario
            String idUsuarioStr = request.getParameter("txtIdUsuario");
            String nombre = request.getParameter("txtNombre");
            String apellidos = request.getParameter("txtApellidos");
            String dniStr = request.getParameter("txtDni");
            String email = request.getParameter("txtEmail");
            String telefonoStr = request.getParameter("txtTelefono");
            String rol = request.getParameter("txtRol");
            String prestamosStr = request.getParameter("txtPrestamos");
            String estado = request.getParameter("txtEstado");

            // Validar que se recibió el ID
            if (idUsuarioStr == null || idUsuarioStr.trim().isEmpty()) {
                System.err.println(">>> ERROR: ID de usuario no proporcionado");
                response.sendRedirect("UsuarioController?accion=listar&error=id_no_proporcionado");
                return;
            }

            int idUsuario = Integer.parseInt(idUsuarioStr);
            System.out.println(">>> ID del usuario a actualizar: " + idUsuario);

            // Validaciones básicas
            if (nombre == null || nombre.trim().isEmpty()) {
                System.err.println(">>> ERROR: Nombre vacío");
                response.sendRedirect("UsuarioController?accion=editar&id=" + idUsuario + "&error=nombre_vacio");
                return;
            }

            if (apellidos == null || apellidos.trim().isEmpty()) {
                System.err.println(">>> ERROR: Apellidos vacíos");
                response.sendRedirect("UsuarioController?accion=editar&id=" + idUsuario + "&error=apellidos_vacios");
                return;
            }

            if (email == null || email.trim().isEmpty()) {
                System.err.println(">>> ERROR: Email vacío");
                response.sendRedirect("UsuarioController?accion=editar&id=" + idUsuario + "&error=email_vacio");
                return;
            }

            // Validar formato de email
            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                System.err.println(">>> ERROR: Formato de email inválido");
                response.sendRedirect("UsuarioController?accion=editar&id=" + idUsuario + "&error=email_invalido");
                return;
            }

            // Parsear números
            int dni = 0;
            int telefono = 0;
            int prestamos = 0;

            try {
                dni = Integer.parseInt(dniStr);
                telefono = Integer.parseInt(telefonoStr);
                prestamos = Integer.parseInt(prestamosStr);
            } catch (NumberFormatException e) {
                System.err.println(">>> ERROR: Formato de número inválido");
                response.sendRedirect("UsuarioController?accion=editar&id=" + idUsuario + "&error=formato_invalido");
                return;
            }

            // Validar DNI (8 dígitos en Perú)
            if (dni < 10000000 || dni > 99999999) {
                System.err.println(">>> ERROR: DNI debe tener 8 dígitos");
                response.sendRedirect("UsuarioController?accion=editar&id=" + idUsuario + "&error=dni_invalido");
                return;
            }

            // Verificar que el usuario existe
            Usuario usuarioExistente = usuarioDAO.obtenerUsuarioPorId(idUsuario);
            if (usuarioExistente == null) {
                System.err.println(">>> ERROR: Usuario no encontrado - ID: " + idUsuario);
                response.sendRedirect("UsuarioController?accion=listar&error=usuario_no_encontrado");
                return;
            }

            // Verificar si el DNI ya existe (excluyendo el usuario actual)
            if (usuarioDAO.existeUsuarioPorDniExcluyendo(dni, idUsuario)) {
                System.err.println(">>> ERROR: DNI ya existe en otro usuario - " + dni);
                response.sendRedirect("UsuarioController?accion=editar&id=" + idUsuario + "&error=dni_duplicado");
                return;
            }

            // Verificar si el email ya existe (excluyendo el usuario actual)
            if (usuarioDAO.existeUsuarioPorEmailExcluyendo(email, idUsuario)) {
                System.err.println(">>> ERROR: Email ya existe en otro usuario - " + email);
                response.sendRedirect("UsuarioController?accion=editar&id=" + idUsuario + "&error=email_duplicado");
                return;
            }

            // Crear el objeto Usuario con los datos actualizados
            Usuario usuarioActualizado = new Usuario();
            usuarioActualizado.setIdUsuario(idUsuario);
            usuarioActualizado.setNombre(nombre.trim());
            usuarioActualizado.setApellidos(apellidos.trim());
            usuarioActualizado.setDni(dni);
            usuarioActualizado.setEmail(email.trim().toLowerCase());
            usuarioActualizado.setTelefono(telefono);
            usuarioActualizado.setRol(rol);
            usuarioActualizado.setPrestamos(prestamos);
            usuarioActualizado.setEstado(estado);

            // Actualizar en la base de datos usando el DAO
            boolean actualizado = usuarioDAO.actualizarUsuario(usuarioActualizado);

            if (actualizado) {
                System.out.println(">>> Usuario actualizado exitosamente - ID: " + idUsuario);
                response.sendRedirect("UsuarioController?accion=listar&mensaje=actualizado");
            } else {
                System.err.println(">>> ERROR: No se pudo actualizar el usuario - ID: " + idUsuario);
                response.sendRedirect("UsuarioController?accion=listar&error=actualizar");
            }

        } catch (NumberFormatException e) {
            System.err.println(">>> ERROR: Formato de número inválido - " + e.getMessage());
            response.sendRedirect("UsuarioController?accion=listar&error=formato_invalido");
        } catch (Exception e) {
            System.err.println(">>> ERROR al actualizar usuario: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("UsuarioController?accion=listar&error=actualizar");
        }
    }

    @Override
    public void destroy() {
        System.out.println(">>> UsuarioController destruido");
        super.destroy();
    }
}