<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Login - Sistema de Biblioteca</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link rel="stylesheet" href="style/styleLogin.css">
</head>
<body>
	<div class="container">
		<div class="row login-container">
			<!-- Panel Izquierdo -->
			<div class="col-md-5 login-left d-none d-md-flex">
				<div>
					<i class="fas fa-book-reader"></i>
					<h2>Sistema de Gestion de Bibliotecas</h2>
					<h3 style="color: black; font-weight: 700;">BiblioSystem</h3>
					<p>Administra tu coleccion de libros, prestamos y usuarios de
						manera eficiente y moderna</p>
					<br>
					<br>
					<div class="mt-4">
						Gestion completa de libros<br>
						<br> Control de prestamos<br>
						<br>
					</div>
				</div>
			</div>

			<div class="col-md-7 login-right">
				<h3 class="text-center">¡Bienvenido!</h3>
				<p class="login-subtitle text-center">Inicia sesion para acceder
					al sistema</p>

				<%
				String error = request.getParameter("error");
				if (error != null) {
				%>
				<div class="alert alert-danger alert-dismissible fade show"
					role="alert">
					<i class="fas fa-exclamation-circle me-2"></i>
					<%
					if ("1".equals(error)) {
					%>
					<strong>Error:</strong> Usuario o contraseña incorrectos
					<%
					} else if ("2".equals(error)) {
					%>
					<strong>Acceso denegado:</strong> Debe iniciar sesion para acceder
					al sistema
					<%
					} else {
					%>
					<strong>Error:</strong> Ocurrio un problema al procesar la
					solicitud
					<%
					}
					%>
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
				<%
				}
				%>

				<%
				String mensaje = request.getParameter("mensaje");
				if (mensaje != null) {
					if ("logout".equals(mensaje)) {
				%>
				<div class="alert alert-success alert-dismissible fade show"
					role="alert">
					<i class="fas fa-check-circle me-2"></i> <strong>Sesion
						cerrada:</strong> Has cerrado sesion correctamente
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
				<%
				} else if ("registro".equals(mensaje)) {
				%>
				<div class="alert alert-success alert-dismissible fade show"
					role="alert">
					<i class="fas fa-check-circle me-2"></i> <strong>Registro
						exitoso:</strong> Ya puedes iniciar sesion con tus credenciales
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
				<%
				}
				}
				%>

				<form action="LoginController" method="post">
					<input type="hidden" name="accion" value="login">
					<div class="mb-4">
						<label for="usuario" class="form-label"> <i
							class="fas fa-user me-2"></i>Usuario
						</label>
						<div class="input-group">
							<span class="input-group-text"> <i class="fas fa-user"></i>
							</span> <input type="text" class="form-control" id="usuario"
								name="txtUsuarioLogin" placeholder="Ingrese su usuario" required
								autofocus>
						</div>
					</div>

					<div class="mb-4">
						<label for="password" class="form-label"> <i
							class="fas fa-lock me-2"></i>Contraseña
						</label>
						<div class="input-group">
							<span class="input-group-text"> <i class="fas fa-lock"></i>
							</span> <input type="password" class="form-control" id="password"
								name="txtPasswordLogin" placeholder="Ingrese su contraseña"
								required>
						</div>
					</div>

					<div class="d-flex justify-content-between align-items-center mb-4">
						<div class="form-check">
							<input class="form-check-input" type="checkbox" id="recordar"
								name="recordar"> <label class="form-check-label"
								for="recordar"> Recordar sesion </label>
						</div>
						<a href="#" class="text-end"
							onclick="alert('Contacte al administrador'); return false;">
							¿Olvidaste tu contraseña? </a>
					</div>

					<button type="submit" class="btn btn-primary btn-login w-100">
						<i class="fas fa-sign-in-alt me-2"></i>Iniciar Sesion
					</button>
				</form>

				<div class="divider">
					<span>O</span>
				</div>

				<div class="text-center">
					<p class="mb-0">
						¿No tienes una cuenta? <a href="registro.jsp" class="fw-bold">Registrate
							aqui</a>
					</p>
				</div>

				<div class="text-center mt-4">
					<small class="text-muted"> <i
						class="fas fa-shield-alt me-1"></i> Tus datos estan protegidos y
						seguros
					</small>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
	<script>
	// Auto-cerrar alertas despues de 5 segundos
	setTimeout(() => {
		const alerts = document.querySelectorAll('.alert');
		alerts.forEach(alert => {
			const bsAlert = new bootstrap.Alert(alert);
			bsAlert.close();
		});
	}, 5000);
	</script>
</body>
</html>
