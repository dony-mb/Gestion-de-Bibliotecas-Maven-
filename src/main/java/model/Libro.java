package model;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_libro")
    private int idLibro;

    @Column(name = "isbn_libro")
    private String isbn;

    @Column(name = "titulo_libro")
    private String titulo;

    @Column(name = "autor_libro")
    private String autor;

    @Column(name = "categoria_libro")
    private String categoria;

    @Column(name = "editorial_libro")
    private String editorial;

    @Column(name = "stock_libro")
    private int stock;

    @Column(name = "estado_libro")
    private String estado;

    // Constructor vacío obligatorio
    public Libro() {}

    public Libro(String isbn, String titulo, String autor, String categoria,
                 String editorial, int stock, String estado) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.editorial = editorial;
        this.stock = stock;
        this.estado = estado;
    }

    // GETTERS Y SETTERS
    public int getIdLibro() { return idLibro; }
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}