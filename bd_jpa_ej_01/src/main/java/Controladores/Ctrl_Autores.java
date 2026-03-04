package Controladores;

import Modelos.*;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.swing.JOptionPane;

public class Ctrl_Autores {

    private EntityManagerFactory emf;
    private EntityManager em;
    private List<Autor> listaautores;
    private Query query;

    public Ctrl_Autores(EntityManagerFactory emf) {
        this.emf = emf;
        this.listaautores = new ArrayList<>();

    }

    public int alta(String nombre, List<Libro> listaLibros) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return -1; 
        }
        if (listaLibros == null) {
            listaLibros = new ArrayList<>();
        }

        em = emf.createEntityManager(); 
        if (em == null) {
            return -2; 
        }
        try {
            em.getTransaction().begin();

            Autor autor = new Autor();
            autor.setNomAutor(nombre);

            for (Libro libro : listaLibros) {
                libro.setAutor(autor);
            }
            autor.setLibroList(listaLibros);
            em.persist(autor); 
            em.getTransaction().commit(); 

           
            actualizarListaAutores();
            return 0; 
        } catch (Exception e) {
            em.getTransaction().rollback(); 
            e.printStackTrace();
            return -1; 
        } finally {
            em.close(); 
        }
    }

    public void actualizarListaAutores() {
        EntityManager emActualizacion = emf.createEntityManager(); 
        try {
            Query query = emActualizacion.createNamedQuery("Autor.findAll", Autor.class);
            listaautores = query.getResultList(); 
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            emActualizacion.close(); 
        }
    }

    //baja
    public int baja(Autor autor) {
        EntityManager em = emf.createEntityManager();
        if (em == null) {
            return -3;
        }
        try {
            Autor autorExistente = em.find(Autor.class, autor.getIdAutor());
            if (autorExistente == null) {
                return -2;
            }
            if (autorExistente.getLibroList() != null && !autorExistente.getLibroList().isEmpty()) {
                return -1;
            }
            em.getTransaction().begin();
            em.remove(em.merge(autorExistente));
            em.getTransaction().commit();
            return 1;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return -3;
        } finally {
            em.close();
        }
    }

    //buscar por nombre
    public List<Autor> buscarPorNombre(String nombre) {
        EntityManager em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        Query query = em.createNamedQuery("Autor.findByNomAutor");
        query.setParameter("nomAutor", "%" + nombre + "%");
        listaautores = query.getResultList();
        return listaautores;

    }

    //Buscar por categoria
    public List<Autor> buscarPorCategoria(Categoria categoria) {
        EntityManager em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        Query query = em.createNamedQuery("Autor.findByCategoria");
        query.setParameter("nomCategoria", categoria.getNomCategoria());
        listaautores = query.getResultList();
        return listaautores;
    }

    // Buscar pro id
    public Autor buscarPorId(int idAutor) {
        em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        try {
            Autor autor = em.find(Autor.class, idAutor);
            if (autor != null) {
                em.refresh(autor);
            }
            return autor;
        } finally {
            em.close();
        }
    }
    
    public Autor buscarPorNombredevuelveAutor(String nombre) {
        em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        try {
            query = em.createNamedQuery("Autor.findByNomAutor2");
            query.setParameter("nomAutor", nombre);
            listaautores = query.getResultList();
            if(listaautores.isEmpty()){
                return null;
            }
            return listaautores.get(0);
        } finally {
            em.close();
        }
    }

    //buscar en la lista
    public Autor buscarAutorEnLista(Autor a) {
        listaautores = lista();
        for (Autor autor : listaautores) {
            if (autor.getNomAutor().trim().equalsIgnoreCase(a.getNomAutor().trim())) {
                return autor;
            }
        }
        return null;
    }

//modificar
    public void modificar(int id, String nuevoNombre) {
        EntityManager em = emf.createEntityManager();
        if (em == null) {
            return;
        }
        em.getTransaction().begin();
        Autor a = em.find(Autor.class, id);
        a.setNomAutor(nuevoNombre);
        em.merge(a);
        em.getTransaction().commit();
        em.close();
    }

    //listar
    public List<Autor> lista() {
        this.em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        return em.createNamedQuery("Autor.findAll").getResultList();
    }

}
