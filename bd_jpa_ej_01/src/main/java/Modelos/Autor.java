
package Modelos;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "autores",
        uniqueConstraints = @UniqueConstraint(columnNames = "nomAutor"))
@NamedQueries({
    @NamedQuery(name = "Autor.findAll", query = "SELECT a FROM Autor a ORDER BY a.idAutor"),
    @NamedQuery(name = "Autor.findByIdAutor", query = "SELECT a FROM Autor a WHERE a.idAutor = :idAutor"),
    @NamedQuery(name = "Autor.findByNomAutor", query = "SELECT a FROM Autor a WHERE a.nomAutor LIKE :nomAutor"),
    @NamedQuery(name = "Autor.findByNomAutor2", query = "SELECT a FROM Autor a WHERE a.nomAutor = :nomAutor"),
    @NamedQuery(name = "Autor.findByCategoria", query = "SELECT a FROM Autor a JOIN a.libroList l JOIN l.listaCategorias c WHERE c.nomCategoria = :nomCategoria")
})
public class Autor implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idAutor;
    private String nomAutor;
    @OneToMany(cascade = CascadeType.PERSIST, mappedBy = "autor")
    private List<Libro> libroList;

    public Autor() {
    }

    public Autor(String nomAutor) {
        this.nomAutor = nomAutor;
    }

    public Autor(int idAutor) {
        this.idAutor = idAutor;
    }

    public Autor(int idAutor, String nomAutor) {
        this.idAutor = idAutor;
        this.nomAutor = nomAutor;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }

    public String getNomAutor() {
        return nomAutor;
    }

    public void setNomAutor(String nomAutor) {
        this.nomAutor = nomAutor;
    }

    public List<Libro> getLibroList() {
        return libroList;
    }

    public void setLibroList(List<Libro> libroList) {
        this.libroList = libroList;
    }

    @Override
    public String toString() {
        return nomAutor;
    }

}
