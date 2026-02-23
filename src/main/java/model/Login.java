package model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "login")
public class Login {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_login")
    private int idLogin;

    @Column(name = "usuario_login", unique = true)
    private String usuario;

    @Column(name = "password_login")
    private String password;

    @Column(name = "estado_login", nullable = false)
    private String estado;

    @Column(name = "fecha_creacion")
    private Timestamp fechaCreacion;

    @Column(name = "ultimo_acceso")
    private Timestamp ultimoAcceso;

    public Login() {}

    public Login(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
        this.estado = "Activo";
    }

    // GETTERS Y SETTERS

    public int getIdLogin() { return idLogin; }
    public void setIdLogin(int idLogin) { this.idLogin = idLogin; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Timestamp getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Timestamp fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Timestamp getUltimoAcceso() { return ultimoAcceso; }
    public void setUltimoAcceso(Timestamp ultimoAcceso) { this.ultimoAcceso = ultimoAcceso; }
}