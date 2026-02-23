<%@page import="java.util.List"%>
<%@page import="model.Prestamo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<Prestamo> listaPrestamos = 
        (List<Prestamo>) request.getAttribute("listaPrestamos");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Préstamos</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-4">

    <h2 class="mb-4">
        <i class="fas fa-book-reader"></i> Gestión de Préstamos
    </h2>

    <div class="card shadow-sm">
        <div class="card-body">

            <table class="table table-hover table-bordered align-middle">
                <thead class="table-dark text-center">
                    <tr>
                        <th>ID</th>
                        <th>Usuario</th>
                        <th>Libro</th>
                        <th>Fecha Préstamo</th>
                        <th>Fecha Devolución</th>
                        <th>Estado</th>
                        <th>Acción</th>
                    </tr>
                </thead>

                <tbody>
                <%
                    if (listaPrestamos != null && !listaPrestamos.isEmpty()) {
                        for (Prestamo p : listaPrestamos) {

                            String badgeClass = "bg-success";
                            if ("DEVUELTO".equalsIgnoreCase(p.getEstado())) {
                                badgeClass = "bg-secondary";
                            }
                %>

                    <tr class="text-center">
                        <td><%=p.getIdPrestamo()%></td>

                        <!-- Usuario -->
                        <td>
                            <%= (p.getUsuario() != null) 
                                ? p.getUsuario().getNombre() + " " + p.getUsuario().getApellidos()
                                : "Sin usuario" %>
                        </td>

                        <!-- Libro -->
                        <td>
                            <%= (p.getLibro() != null)
                                ? p.getLibro().getTitulo()
                                : "Sin libro" %>
                        </td>

                        <td><%=p.getFechaPrestamo()%></td>
                        <td><%=p.getFechaDevolucion()%></td>

                        <td>
                            <span class="badge <%=badgeClass%>">
                                <%=p.getEstado()%>
                            </span>
                        </td>

                        <td>
                        <% if ("ACTIVO".equalsIgnoreCase(p.getEstado())) { %>

                            <a href="PrestamoController?accion=devolver&id=<%=p.getIdPrestamo()%>" 
                               class="btn btn-sm btn-success">
                                <i class="fas fa-check"></i> Devolver
                            </a>

                        <% } else { %>

                            <span class="text-muted">
                                <i class="fas fa-check-circle"></i> Devuelto
                            </span>

                        <% } %>
                        </td>
                    </tr>

                <%
                        }
                    } else {
                %>

                    <tr>
                        <td colspan="7" class="text-center text-muted py-4">
                            No hay préstamos registrados
                        </td>
                    </tr>

                <%
                    }
                %>
                </tbody>

            </table>

        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>