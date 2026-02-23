package model;

import jakarta.persistence.*;

/**
 * Entidad JPA para la tabla usuarios
 * Representa un usuario del sistema de biblioteca
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private int idUsuario;

    @Column(name = "nombre_us", nullable = false, length = 100)
    private String nombre;

    @Column(name = "apellidos_us", nullable = false, length = 100)
    private String apellidos;

    @Column(name = "dni_us", nullable = false, unique = true)
    private int dni;

    @Column(name = "email_us", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "telefono_us", nullable = false)
    private int telefono;

    @Column(name = "rol_us", nullable = false, length = 50)
    private String rol;

    @Column(name = "prestamos_usu", nullable = false)
    private int prestamos;

    @Column(name = "estado_usu", nullable = false, length = 50)
    private String estado;

    // Constructor por defecto (requerido por JPA)
    public Usuario() {
    }

    // Constructor completo
    public Usuario(String nombre, String apellidos, int dni, String email, 
                   int telefono, String rol, int prestamos, String estado) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.email = email;
        this.telefono = telefono;
        this.rol = rol;
        this.prestamos = prestamos;
        this.estado = estado;
    }

    // Getters y Setters
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public int getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(int prestamos) {
        this.prestamos = prestamos;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Método toString para debugging
    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", dni=" + dni +
                ", email='" + email + '\'' +
                ", telefono=" + telefono +
                ", rol='" + rol + '\'' +
                ", prestamos=" + prestamos +
                ", estado='" + estado + '\'' +
                '}';
    }

    // Método equals basado en ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return idUsuario == usuario.idUsuario;
    }

    // Método hashCode basado en ID
    @Override
    public int hashCode() {
        return Integer.hashCode(idUsuario);
    }
}
