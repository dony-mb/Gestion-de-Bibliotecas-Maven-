<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="model.Usuario"%>

<%
List<Usuario> listaUsuarios = (List<Usuario>) request.getAttribute("listaUsuarios");

if (listaUsuarios == null) {
	response.sendRedirect("UsuarioController?accion=listar");
	return;
}

// ===== ESTADÍSTICAS =====
int totalUsuarios = listaUsuarios.size();
int activos = 0;
int conPrestamos = 0;

for (Usuario u : listaUsuarios) {

	if ("Activo".equalsIgnoreCase(u.getEstado())) {
		activos++;
	}

	if (u.getPrestamos() > 0) {
		conPrestamos++;
	}
}

String mensaje = request.getParameter("mensaje");
String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html lang="es">

<jsp:include page="templades/head.jsp"></jsp:include>
<link rel="stylesheet" href="style/styleUsuarios.css">

<body>

<!-- SIDEBAR -->
<section class="sidebar">
	<div class="p-4 text-center border-bottom border-light">
		<i class="fas fa-book-reader fa-3x mb-2"></i>
		<h5>BiblioSystem</h5>
	</div>
	<nav class="nav flex-column mt-3">
		<a class="nav-link" href="libros.jsp">
			<i class="fas fa-book me-2"></i> Libros
		</a>
		<a class="nav-link" href="prestamos.jsp">
			<i class="fas fa-hand-holding me-2"></i> Prestamos
		</a>
		<a class="nav-link active" href="UsuarioController?accion=listar">
			<i class="fas fa-users me-2"></i> Usuarios
		</a>
		<hr class="text-white mx-3">
		<a class="nav-link" href="LogoutServlet">
			<i class="fas fa-sign-out-alt me-2"></i> Cerrar Sesion
		</a>
	</nav>
</section>

<main class="main-content">

<nav class="navbar navbar-light">
	<div class="container-fluid">
		<h2>Gestion de Usuarios</h2>
	</div>
</nav>

<div class="p-4">

<!-- ALERTAS -->
<% if ("guardado".equals(mensaje)) { %>
<div class="alert alert-success">Usuario guardado correctamente</div>
<% } %>

<% if ("actualizado".equals(mensaje)) { %>
<div class="alert alert-success">Usuario actualizado correctamente</div>
<% } %>

<% if ("eliminado".equals(mensaje)) { %>
<div class="alert alert-success">Usuario eliminado correctamente</div>
<% } %>

<% if (error != null) { %>
<div class="alert alert-danger">Error al procesar la solicitud</div>
<% } %>


<!-- ===== ESTADÍSTICAS ===== -->
<div class="row mb-4">

	<div class="col-md-3">
		<div class="card bg-primary text-white">
			<div class="card-body">
				<h6>Total Usuarios</h6>
				<h3><%= totalUsuarios %></h3>
			</div>
		</div>
	</div>

	<div class="col-md-3">
		<div class="card bg-success text-white">
			<div class="card-body">
				<h6>Activos</h6>
				<h3><%= activos %></h3>
			</div>
		</div>
	</div>

	<div class="col-md-3">
		<div class="card bg-info text-white">
			<div class="card-body">
				<h6>Con Prestamos</h6>
				<h3><%= conPrestamos %></h3>
			</div>
		</div>
	</div>

</div>


<!-- ===== TABLA ===== -->
<div class="card">
	<div class="card-body table-responsive">

	<table class="table table-hover">
		<thead>
			<tr>
				<th>Nombre</th>
				<th>DNI</th>
				<th>Email</th>
				<th>Telefono</th>
				<th>Rol</th>
				<th>Prestamos</th>
				<th>Estado</th>
				<th>Acciones</th>
			</tr>
		</thead>
		<tbody>

		<% if (!listaUsuarios.isEmpty()) { %>

			<% for (Usuario u : listaUsuarios) {

				int cantidadPrestamos = u.getPrestamos();
				String badgePrestamos = cantidadPrestamos > 0
						? "bg-info"
						: "bg-secondary";

				String badgeEstado = "Activo".equalsIgnoreCase(u.getEstado())
						? "bg-success"
						: "bg-danger";
			%>

			<tr>
				<td><%= u.getNombre() %> <%= u.getApellidos() %></td>
				<td><%= u.getDni() %></td>
				<td><%= u.getEmail() %></td>
				<td><%= u.getTelefono() %></td>
				<td><%= u.getRol() %></td>

				<td>
					<span class="badge <%= badgePrestamos %>">
						<%= cantidadPrestamos %>
					</span>
				</td>

				<td>
					<span class="badge <%= badgeEstado %>">
						<%= u.getEstado() %>
					</span>
				</td>

				<td>
					<a href="UsuarioController?accion=editar&id=<%= u.getIdUsuario() %>"
						class="btn btn-sm btn-warning">
						Editar
					</a>

					<a href="UsuarioController?accion=eliminar&id=<%= u.getIdUsuario() %>"
						class="btn btn-sm btn-danger"
						onclick="return confirm('¿Eliminar usuario?')">
						Eliminar
					</a>
				</td>
			</tr>

			<% } %>

		<% } else { %>

			<tr>
				<td colspan="8" class="text-center">
					No hay usuarios registrados
				</td>
			</tr>

		<% } %>

		</tbody>
	</table>

	</div>
</div>

</div>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>