package Modelos;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;

@Entity
@Table(name = "libros")
@NamedQueries({
    @NamedQuery(name = "Libro.findAll", query = "SELECT l FROM Libro l"),
    @NamedQuery(name = "Libro.findByIdLibros", query = "SELECT l FROM Libro l WHERE l.idLibros = :idLibros"),
    @NamedQuery(name = "Libro.findByTitulo", query = "SELECT l FROM Libro l WHERE l.titulo = :titulo"),
    @NamedQuery(name = "Libro.findByNomTitulo", query = "SELECT l FROM Libro l WHERE l.titulo LIKE :titulo"),
    @NamedQuery(name = "Libro.findByCategoria", query = "SELECT l FROM Libro l JOIN l.listaCategorias c WHERE c.nomCategoria = :nomCategoria"),
    @NamedQuery(name = "Libro.findByFechaPublicacion", query = "SELECT l FROM Libro l WHERE l.fechaPublicacion = :fechaPublicacion"),
    @NamedQuery(name = "Libro.findByPrecio", query = "SELECT COUNT(l) FROM Libro l JOIN l.listaCategorias c WHERE c.nomCategoria = :nomCategoria")})
public class Libro implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idLibros;
    private String titulo;
    @Temporal(TemporalType.DATE)
    private Calendar fechaPublicacion;
    private double precio;

    //many to many de libros-->categorias
    @JoinTable(name = "libros_categorias",
            joinColumns = {
                @JoinColumn(name = "libro", referencedColumnName = "idLibros")},
            inverseJoinColumns = {
                @JoinColumn(name = "categoria", referencedColumnName = "idCategoria")})
    @ManyToMany
    private List<Categoria> listaCategorias;
    //many to one de libros-->autores
    @JoinColumn(name = "autor", referencedColumnName = "idAutor")
    @ManyToOne
    private Autor autor;

    public Libro() {
    }

    public Libro(Integer idLibros) {
        this.idLibros = idLibros;
    }

    public Libro(Integer idLibros, double precio) {
        this.idLibros = idLibros;
        this.precio = precio;
    }

    public Integer getIdLibros() {
        return idLibros;
    }

    public void setIdLibros(Integer idLibros) {
        this.idLibros = idLibros;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Calendar getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(Calendar fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public List<Categoria> getListaCategorias() {
        return listaCategorias;
    }

    public void setListaCategorias(List<Categoria> listaCategorias) {
        this.listaCategorias = listaCategorias;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Modelos.Libro[ idLibros=" + idLibros + " ]";
    }

}
