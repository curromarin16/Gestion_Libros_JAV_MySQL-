
package Modelos;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "categorias",
        uniqueConstraints = @UniqueConstraint(columnNames = "nomCategoria"))
@NamedQueries({
    @NamedQuery(name = "Categoria.findAll", query = "SELECT c FROM Categoria c ORDER BY c.idCategoria"),
    @NamedQuery(name = "Categoria.findByIdCategoria", query = "SELECT c FROM Categoria c WHERE c.idCategoria = :idCategoria"),
    @NamedQuery(name = "Categoria.findByNomCategoria", query = "SELECT c FROM Categoria c WHERE c.nomCategoria LIKE :nomCategoria"),
    @NamedQuery(name = "Categoria.contarLibros", query = "SELECT COUNT(l) FROM Libro l JOIN l.listaCategorias c WHERE c = :categoria")
})
public class Categoria implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCategoria;
    private String nomCategoria;
    //many to many de categorias-->libros
    @ManyToMany(mappedBy = "listaCategorias") 
    private List<Libro> listaLibros;

    public Categoria() {
    }

    public Categoria(String nomCategoria) {
        this.nomCategoria = nomCategoria;
    }

    
    public Categoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Categoria(int idCategoria, String nomCategoria) {
        this.idCategoria = idCategoria;
        this.nomCategoria = nomCategoria;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNomCategoria() {
        return nomCategoria;
    }

    public void setNomCategoria(String nomCategoria) {
        this.nomCategoria = nomCategoria;
    }

    public List<Libro> getListaLibros() {
        return listaLibros;
    }

    public void setListaLibros(List<Libro> listaLibros) {
        this.listaLibros = listaLibros;
    }
    

    @Override
    public String toString() {
        return nomCategoria;
    }
    
}
