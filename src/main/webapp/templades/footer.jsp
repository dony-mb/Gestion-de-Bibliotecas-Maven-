<footer class="footer-gradient">
    <div class="container-fluid py-4 footer-bg-gradient">
        <div class="row">
            <div class="col-md-4 text-center text-md-start">
                <h5><i class="fas fa-book-reader me-2"></i>BiblioSystem</h5>
                <p class="mb-0">Sistema de Gestión de Bibliotecas</p>
            </div>

            <div class="col-md-4 text-center">
                <p class="mb-0">© 2025 Todos los derechos reservados</p>
            </div>

            <div class="col-md-4 text-center text-md-end">
                <a href="#" class="me-3"><i class="fab fa-facebook"></i></a>
                <a href="#" class="me-3"><i class="fab fa-twitter"></i></a>
                <a href="#" class="me-3"><i class="fab fa-instagram"></i></a>
                <a href="#"><i class="fab fa-linkedin"></i></a>
            </div>
        </div>
    </div>
</footer>
<style>

.footer-gradient { margin-top: auto; }

.footer-bg-gradient {
    background: white;
    color: black;
    border: none;
	box-shadow: 0 15px 35px rgba(0, 0, 0, 0.08);
}

/* texto dentro del footer */
.footer-bg-gradient,
.footer-bg-gradient p,
.footer-bg-gradient h5,
.footer-bg-gradient h6 {
    color: black;
}

/* enlaces e iconos */
.footer-bg-gradient a {
    color: black;
    text-decoration: none;
    transition: all 0.3s;
}
.footer-bg-gradient a:hover {
    opacity: 0.8;
    transform: translateY(-2px);
}

/* sticky footer */
body {
    display: flex;
    flex-direction: column;
    min-height: 100vh;
}
.main-content { flex: 1; }

</style>