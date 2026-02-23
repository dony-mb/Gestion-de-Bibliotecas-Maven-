<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Registro - Sistema de Biblioteca</title>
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
			<!-- PANEL IZQUIERDO -->
			<div class="col-md-5 login-left d-none d-md-flex">
				<div>
					<i class="fas fa-user-plus"></i>
					<h2>Unete a Nuestro Sistema</h2>
					<p>Crea tu cuenta para administrar el sistema de gestion de
						inventario</p>
					<br>
					<br>
					<div class="mt-3">
						Acceso completo<br>
						<br> Gestion de prestamos<br>
						<br> Gestion de usuarios<br>
						<br> Gestion de libros<br>
					</div>
				</div>
			</div>

			<div class="col-md-7 login-right">
				<h3 class="text-center">Crear Cuenta</h3>
				<p class="login-subtitle text-center">Completa el formulario
					para registrarte</p>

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
					<strong>Error:</strong> Todos los campos son obligatorios
					<%
					} else if ("2".equals(error)) {
					%>
					<strong>Error:</strong> Las contraseñas no coinciden
					<%
					} else if ("3".equals(error)) {
					%>
					<strong>Error:</strong> El usuario debe tener al menos 4 caracteres
					y la contraseña 6
					<%
					} else if ("4".equals(error)) {
					%>
					<strong>Error:</strong> Este usuario ya existe, elige otro
					<%
					} else {
					%>
					<strong>Error:</strong> No se pudo completar el registro
					<%
					}
					%>
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
				<%
				}
				%>

				<form action="<%=request.getContextPath()%>/LoginController"
					method="post" id="formRegistro">
					<input type="hidden" name="accion" value="registro">

					<div class="mb-3">
						<label for="usuario" class="form-label"> <i
							class="fas fa-user me-2"></i>Usuario *
						</label>
						<div class="input-group">
							<span class="input-group-text"> <i class="fas fa-user"></i>
							</span> <input type="text" class="form-control" id="usuario"
								name="usuario" placeholder="Minimo 4 caracteres" minlength="4"
								required autofocus>
						</div>
						<small class="text-muted">Este sera tu nombre de usuario
							para iniciar sesion</small>
					</div>

					<div class="mb-3">
						<label for="password" class="form-label"> <i
							class="fas fa-lock me-2"></i>Contraseña *
						</label>
						<div class="input-group">
							<span class="input-group-text"> <i class="fas fa-lock"></i>
							</span> <input type="password" class="form-control" id="password"
								name="password" placeholder="Minimo 6 caracteres" minlength="6"
								required>
						</div>
					</div>

					<div class="mb-3">
						<label for="confirmPassword" class="form-label"> <i
							class="fas fa-lock me-2"></i>Confirmar Contraseña *
						</label>
						<div class="input-group">
							<span class="input-group-text"> <i class="fas fa-lock"></i>
							</span> <input type="password" class="form-control" id="confirmPassword"
								name="confirmPassword" placeholder="Repite tu contraseña"
								minlength="6" required>
						</div>
						<small class="text-muted" id="passwordMatch"></small>
					</div>

					<div class="form-check mb-4">
						<input class="form-check-input" type="checkbox" id="terminos"
							required> <label class="form-check-label" for="terminos">
							Acepto los <a href="#"
							onclick="alert('Terminos y condiciones'); return false;">terminos
								y condiciones</a>
						</label>
					</div>

					<button type="submit" class="btn btn-primary btn-login w-100">
						<i class="fas fa-user-plus me-2"></i>Crear Cuenta
					</button>
				</form>

				<div class="divider">
					<span>O</span>
				</div>

				<div class="text-center">
					<p class="mb-0">
						¿Ya tienes una cuenta? <a href="login.jsp" class="fw-bold">Inicia
							sesion aqui</a>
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
	// Validar que las contraseñas coincidan en tiempo real
	const password = document.getElementById('password');
	const confirmPassword = document.getElementById('confirmPassword');
	const passwordMatch = document.getElementById('passwordMatch');

	function validarPasswords() {
		if (confirmPassword.value === '') {
			passwordMatch.textContent = '';
			passwordMatch.className = 'text-muted';
			return;
		}

		if (password.value === confirmPassword.value) {
			passwordMatch.textContent = '✓ Las contraseñas coinciden';
			passwordMatch.className = 'text-success';
		} else {
			passwordMatch.textContent = '✗ Las contraseñas no coinciden';
			passwordMatch.className = 'text-danger';
		}
	}

	password.addEventListener('input', validarPasswords);
	confirmPassword.addEventListener('input', validarPasswords);

	// Validar formulario antes de enviar
	document.getElementById('formRegistro').addEventListener('submit', function(e) {
		if (password.value !== confirmPassword.value) {
			e.preventDefault();
			alert('Las contraseñas no coinciden');
			confirmPassword.focus();
			return false;
		}
	});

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