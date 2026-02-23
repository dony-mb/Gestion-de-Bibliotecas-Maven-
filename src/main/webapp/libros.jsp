<%@page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="model.Libro"%>
<%@page import="java.util.List"%>
<!DOCTYPE html>
<html>
<jsp:include page="templades/head.jsp"></jsp:include>
<link rel="stylesheet" href="style/styleLibros.css">
<body>
	<!-- BARRA DE NAVEGACION -->
	<section class="sidebar">
		<div class="p-4 text-center border-bottom border-light">
			<i class="fas fa-book-reader fa-3x mb-2"></i>
			<h5>BiblioSystem</h5>
		</div>
		<nav class="nav flex-column mt-3">

			<a class="nav-link active" href="LibroController?accion=listar">
				<i class="fas fa-book me-2"></i> Libros
			</a> <a class="nav-link" href="prestamos.jsp"> <i
				class="fas fa-hand-holding me-2"></i> Prestamos
			</a> <a class="nav-link" href="usuarios.jsp"> <i
				class="fas fa-users me-2"></i> Usuarios
			</a>

			<hr class="text-white mx-3">
			<a class="nav-link" href="LoginController"> <i
				class="fas fa-sign-out-alt me-2"></i> Cerrar Sesion
			</a>
		</nav>
	</section>
	<!-- BARRA DE NAVEGACION -->



	<main class="main-content">
		<!-- NAV BAR -->
		<nav class="navbar navbar-expand-lg navbar-light">
			<div class="container-fluid">
				<h2 class="mb-0">Gestion de Libros</h2>
				<div class="d-flex align-items-center">
					<div class="dropdown">
						<a class="nav-link dropdown-toggle" href="#" role="button"
							data-bs-toggle="dropdown"> <i
							class="fas fa-user-circle fa-2x"></i>
						</a>
						<ul class="dropdown-menu dropdown-menu-end">
							<li><a class="dropdown-item" href="perfil.jsp"><i
									class="fas fa-user me-2"></i>Mi Perfil</a></li>
							<li><a class="dropdown-item" href="configuracion.jsp"><i
									class="fas fa-cog me-2"></i>Configuracion</a></li>
							<li><hr class="dropdown-divider"></li>
							<li><a class="dropdown-item" href="LogoutServlet"><i
									class="fas fa-sign-out-alt me-2"></i>Cerrar Sesion</a></li>
						</ul>
					</div>
				</div>
			</div>
		</nav>

		<!-- AREA PARA MOSTRAR CONTENIDO DE ERRORES Y AFIRMACIONES -->
		<div class="p-4">
			<%
			String mensaje = request.getParameter("mensaje");
			String error = request.getParameter("error");

			if (mensaje != null) {
				String textoMensaje = "";
				String icono = "";

				if ("guardado".equals(mensaje)) {
					textoMensaje = "Libro guardado exitosamente";
					icono = "fa-check-circle";
				} else if ("actualizado".equals(mensaje)) {
					textoMensaje = "Libro actualizado exitosamente";
					icono = "fa-check-circle";
				} else if ("eliminado".equals(mensaje)) {
					textoMensaje = "Libro eliminado exitosamente";
					icono = "fa-trash";
				}
			%>
			<div class="alert alert-success alert-dismissible fade show"
				role="alert">
				<i class="fas <%=icono%> me-2"></i><strong>¡Éxito!</strong>
				<%=textoMensaje%>
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			</div>
			<%
			}

			if (error != null) {
			String textoError = "Ha ocurrido un error al procesar la solicitud";

			if ("guardar".equals(error)) {
				textoError = "No se pudo guardar el libro";
			} else if ("actualizar".equals(error)) {
				textoError = "No se pudo actualizar el libro";
			} else if ("eliminar".equals(error)) {
				textoError = "No se pudo eliminar el libro";
			}
			%>
			<div class="alert alert-danger alert-dismissible fade show"
				role="alert">
				<i class="fas fa-exclamation-triangle me-2"></i><strong>Error:</strong>
				<%=textoError%>
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			</div>
			<%
			}
			%>
			<!-- AREA PARA MOSTRAR CONTENIDO DE ERRORES Y AFIRMACIONES -->


			<div class="row">
				<!-- COLUMNA IZQUIERDA: FORMULARIO -->
				<div class="col-lg-4 mb-4">
					<div class="card">
						<div class="card-header">
							<h4 class="mb-0">
								<%
								Libro libroEditar = (Libro) request.getAttribute("libro");
								if (libroEditar != null) {
								%>
								<i class="fas fa-edit me-2"></i>Editar Libro
								<%
								} else {
								%>
								<i class="fas fa-plus-circle me-2"></i>Agregar Nuevo Libro
								<%
								}
								%>
							</h4>
						</div>
						<div class="card-body">
							<form action="LibroController" method="post">
								<input type="hidden" name="accion"
									value="<%=libroEditar != null ? "actualizar" : "guardar"%>">
								<%
								if (libroEditar != null) {
								%>
								<input type="hidden" name="txtIdLibro"
									value="<%=libroEditar.getIdLibro()%>">
								<%
								}
								%>

								<div class="mb-3">
									<label class="form-label">ISBN *</label> <input type="text"
										class="form-control" name="txtISBN"
										value="<%=libroEditar != null ? libroEditar.getIsbn() : ""%>"
										required>
								</div>

								<div class="mb-3">
									<label class="form-label">Titulo *</label> <input type="text"
										class="form-control" name="txtTitulo"
										value="<%=libroEditar != null ? libroEditar.getTitulo() : ""%>"
										required>
								</div>

								<div class="mb-3">
									<label class="form-label">Autor *</label> <input type="text"
										class="form-control" name="txtAutor"
										value="<%=libroEditar != null ? libroEditar.getAutor() : ""%>"
										required>
								</div>

								<div class="mb-3">
									<label class="form-label">Editorial *</label> <input
										type="text" class="form-control" name="txtEditorial"
										value="<%=libroEditar != null ? libroEditar.getEditorial() : ""%>"
										required>
								</div>

								<div class="mb-3">
									<label class="form-label">Categoria *</label> <select
										class="form-select" name="txtCategoria" required>
										<option value="">Seleccionar...</option>
										<option
											<%=libroEditar != null && "Ficción".equals(libroEditar.getCategoria()) ? "selected" : ""%>>Ficción</option>
										<option
											<%=libroEditar != null && "Ciencia".equals(libroEditar.getCategoria()) ? "selected" : ""%>>Ciencia</option>
										<option
											<%=libroEditar != null && "Historia".equals(libroEditar.getCategoria()) ? "selected" : ""%>>Historia</option>
										<option
											<%=libroEditar != null && "Tecnología".equals(libroEditar.getCategoria()) ? "selected" : ""%>>Tecnología</option>
										<option
											<%=libroEditar != null && "Literatura".equals(libroEditar.getCategoria()) ? "selected" : ""%>>Literatura</option>
										<option
											<%=libroEditar != null && "Matemáticas".equals(libroEditar.getCategoria()) ? "selected" : ""%>>Matemáticas</option>
										<option
											<%=libroEditar != null && "Filosofía".equals(libroEditar.getCategoria()) ? "selected" : ""%>>Filosofía</option>
									</select>
								</div>

								<div class="mb-3">
									<label class="form-label">Stock *</label> <input type="number"
										class="form-control" name="txtStock" min="0"
										value="<%=libroEditar != null ? libroEditar.getStock() : 1%>"
										required>
								</div>

								<div class="mb-3">
									<label class="form-label">Estado *</label> <select
										class="form-select" name="txtEstado" required>
										<option value="">Seleccionar...</option>
										<option
											<%=(libroEditar == null || "Disponible".equals(libroEditar.getEstado())) ? "selected" : ""%>>Disponible</option>
										<option
											<%=libroEditar != null && "Prestado".equals(libroEditar.getEstado()) ? "selected" : ""%>>Prestado</option>
										<option
											<%=libroEditar != null && "Mantenimiento".equals(libroEditar.getEstado()) ? "selected" : ""%>>Mantenimiento</option>
									</select>
								</div>

								<div class="d-grid gap-2">
									<button type="submit" class="btn btn-primary">
										<i class="fas fa-save me-2"></i><%=libroEditar != null ? "Actualizar" : "Guardar"%>
									</button>
									<%
									if (libroEditar != null) {
									%>
									<a href="LibroController" class="btn btn-secondary"> <i
										class="fas fa-times me-2"></i>Cancelar
									</a>
									<%
									}
									%>
								</div>
							</form>
						</div>
					</div>
				</div>
				<!-- COLUMNA IZQUIERDA: FORMULARIO -->


				<!-- COLUMNA DERECHA: TABLA -->
				<div class="col-lg-8">
					<!-- FILTROS -->
					<div class="card mb-4">
						<div class="card-body">
							<div class="row">
								<div class="col-md-5 mb-2">
									<input type="text" class="form-control" id="searchInput"
										placeholder="Buscar por título, autor o ISBN...">
								</div>
								<div class="col-md-4 mb-2">
									<select class="form-select" id="filterCategoria">
										<option value="">Todas las categorias</option>
										<option>Ficcion</option>
										<option>Ciencia</option>
										<option>Historia</option>
										<option>Tecnologia</option>
										<option>Literatura</option>
										<option>Matematicas</option>
										<option>Filosofia</option>
									</select>
								</div>
								<div class="col-md-3 mb-2">
									<select class="form-select" id="filterEstado">
										<option value="">Todos los estados</option>
										<option>Disponible</option>
										<option>Prestado</option>
										<option>Mantenimiento</option>
									</select>
								</div>
							</div>
						</div>
					</div>
					<!-- FILTROS -->


					<!-- TABLA DE LIBROS -->
					<div class="card">
						<div class="card-body">
							<div class="table-responsive"
								style="max-height: 800px; overflow-y: auto;">
								<table class="table table-hover" id="tablaLibros">
									<thead>
										<tr>
											<th>ID</th>
											<th>ISBN</th>
											<th>Titulo</th>
											<th>Autor</th>
											<th>Categoria</th>
											<th>Editorial</th>
											<th>Stock</th>
											<th>Estado</th>
											<th>Acciones</th>
										</tr>
									</thead>
									<tbody>
										<%
										List<Libro> lista = (List<Libro>) request.getAttribute("listaLibros");
										if (lista != null && !lista.isEmpty()) {
											for (Libro libro : lista) {
												String badgeClass = "bg-success";
												if ("Prestado".equals(libro.getEstado())) {
											badgeClass = "bg-warning";
												} else if ("Mantenimiento".equals(libro.getEstado())) {
											badgeClass = "bg-danger";
												}
										%>
										<tr>
											<td><%=libro.getIdLibro()%></td>
											<td><%=libro.getIsbn()%></td>
											<td><%=libro.getTitulo()%></td>
											<td><%=libro.getAutor()%></td>
											<td><%=libro.getCategoria()%></td>
											<td><%=libro.getEditorial()%></td>
											<td><%=libro.getStock()%></td>
											<td><span class="badge <%=badgeClass%>"><%=libro.getEstado()%></span></td>
											<td><a
												href="LibroController?accion=editar&id=<%=libro.getIdLibro()%>"
												class="btn btn-sm btn-warning" title="Editar"> <i
													class="fas fa-edit"></i>
											</a> <a href="javascript:void(0);" class="btn btn-sm btn-danger"
												data-bs-toggle="modal" data-bs-target="#modalEliminarLibro"
												onclick="setEliminarData(<%=libro.getIdLibro()%>, '<%=libro.getTitulo().replace("'", "\\'")%>')"
												title="Eliminar"> <i class="fas fa-trash"></i>
											</a></td>
										</tr>
										<%
										}
										} else {
										%>
										<tr>
											<td colspan="9" class="text-center text-muted py-4"><i
												class="fas fa-inbox fa-3x mb-2 d-block"></i> No hay libros
												registrados</td>
										</tr>
										<%
										}
										%>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</main>

	<!-- MODAL ELIMINAR LIBRO -->
	<div class="modal fade" id="modalEliminarLibro" tabindex="-1"
		aria-labelledby="modalEliminarLibroLabel" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<div class="modal-header bg-danger text-white">
					<h5 class="modal-title" id="modalEliminarLibroLabel">
						<i class="fas fa-exclamation-triangle me-2"></i>Confirmar
						Eliminacion
					</h5>
					<button type="button" class="btn-close btn-close-white"
						data-bs-dismiss="modal" aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<p>
						¿Está seguro que desea eliminar el libro <strong
							id="libroTituloEliminar"></strong>?
					</p>
					<p class="text-danger mb-0">
						<i class="fas fa-exclamation-circle me-2"></i>Esta acción no se
						puede deshacer.
					</p>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">Cancelar</button>
					<a href="#" id="btnConfirmarEliminar" class="btn btn-danger"> <i
						class="fas fa-trash me-2"></i>Eliminar
					</a>
				</div>
			</div>
		</div>
	</div>

	<jsp:include page="templades/footer.jsp"></jsp:include>

	<script>
	// CERRAR DESPUES DE 3 SEGUNDOS AUTOMATICAMENTE
	const alertas = document.querySelectorAll('.alert');
	alertas.forEach(function(alerta) {
		setTimeout(function() {
			const bsAlert = new bootstrap.Alert(alerta);
			bsAlert.close();
		}, 3000);
	});

	// FUNCION PARA ELIMINAR 
	function setEliminarData(id, titulo) {
		document.getElementById('libroTituloEliminar').textContent = titulo;
		document.getElementById('btnConfirmarEliminar').href = 'LibroController?accion=eliminar&id=' + id;
	}

	// BUSQUEDA Y FILTROS EN TIEMPO REAL 
	const searchInput = document.getElementById('searchInput');
	const filterCategoria = document.getElementById('filterCategoria');
	const filterEstado = document.getElementById('filterEstado');

	if (searchInput) {
		searchInput.addEventListener('keyup', filtrarTabla);
	}
	if (filterCategoria) {
		filterCategoria.addEventListener('change', filtrarTabla);
	}
	if (filterEstado) {
		filterEstado.addEventListener('change', filtrarTabla);
	}

	function filtrarTabla() {
		const searchValue = searchInput.value.toLowerCase();
		const categoria = filterCategoria.value.toLowerCase();
		const estado = filterEstado.value.toLowerCase();
		const tabla = document.getElementById('tablaLibros');
		const tbody = tabla.getElementsByTagName('tbody')[0];
		const filas = tbody.getElementsByTagName('tr');

		for (let i = 0; i < filas.length; i++) {
			const fila = filas[i];
			
			// Si es la fila de "No hay registros", no filtrar
			if (fila.cells.length === 1) {
				continue;
			}
			
			if (fila.cells.length > 1) {
				const isbn = fila.cells[1].textContent.toLowerCase();
				const titulo = fila.cells[2].textContent.toLowerCase();
				const autor = fila.cells[3].textContent.toLowerCase();
				const categoriaLibro = fila.cells[4].textContent.toLowerCase();
				const estadoLibro = fila.cells[7].textContent.toLowerCase();

				const coincideTexto = isbn.includes(searchValue) || 
				                     titulo.includes(searchValue) || 
				                     autor.includes(searchValue);
				const coincideCategoria = categoria === '' || categoriaLibro.includes(categoria);
				const coincideEstado = estado === '' || estadoLibro.includes(estado);

				fila.style.display = (coincideTexto && coincideCategoria && coincideEstado) ? '' : 'none';
			}
		}
	}
	</script>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>