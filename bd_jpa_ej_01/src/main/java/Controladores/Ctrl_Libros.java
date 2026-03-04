package Controladores;

import Modelos.*;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.swing.JOptionPane;

public class Ctrl_Libros {

    private EntityManagerFactory emf;
    private EntityManager em;
    private List<Libro> listalibros;
    private Query query;

    public Ctrl_Libros(EntityManagerFactory emf) {
        this.emf = emf;
    }

    //alta
    public int alta(Libro l) {
        if (l == null) {
            return -1;
        }

        this.em = emf.createEntityManager();
        if (em == null) {
            return -1;
        }

        em.getTransaction().begin();
        em.persist(l);
        em.getTransaction().commit();
        em.close();
        return 1;

    }

    //baja
    public int baja(int idLibro) {

        try {
            this.em = emf.createEntityManager();
            if (em == null) {
                return -2;
            }
            em.getTransaction().begin();
            Libro l = em.getReference(Libro.class, idLibro);
            if (l == null) {
                return -1;
            }
            em.remove(l);
            em.getTransaction().commit();
            return 1;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return -2;
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    //buscar
    public Libro buscar(Libro libro) {
        EntityManager em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        try {
            query = em.createNamedQuery("Libro.findByTitulo");
            query.setParameter("titulo", libro.getTitulo());
            return (Libro) query.getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    //buscarporid
    public Libro buscarPorId(int id) {
        EntityManager em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        try {
            return em.find(Libro.class, id);
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    //buscar por categoria
    public List<Libro> buscarporcategoria(String nombre) {
        em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        query = em.createNamedQuery("Libro.findByCategoria");
        query.setParameter("nomCategoria", nombre);
        listalibros = query.getResultList();
        em.close();
        return listalibros;
    }

    //buscar por titulo
    public Libro buscarPorTitulo(String titulo) {
        em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        try {
            Query query = em.createNamedQuery("Libro.findByTitulo");
            query.setParameter("titulo", titulo);
            return (Libro) query.getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

//buscar por titulo devolviendo lista (usa like para consultar)
    public List<Libro> buscarPorTitulounaLista(String nombre) {
        em = emf.createEntityManager();
        if (em == null) {
            return null;
        }
        query = em.createNamedQuery("Libro.findByNomTitulo");
        query.setParameter("titulo", nombre);
        listalibros = query.getResultList();
        em.close();
        return listalibros;
    }

    //modificar
    public void modificarTituloyPrecio(int id, String nuevotitulo, double nuevoprecio) {
        em = emf.createEntityManager();
        if (em == null) {
            return;
        }

        em.getTransaction().begin();
        Libro l = em.find(Libro.class, id);
        l.setTitulo(nuevotitulo);
        l.setPrecio(nuevoprecio);
        em.merge(l);
        em.getTransaction().commit();
        em.close();
    }

    //
    //listar
    public List<Libro> lista() {
        this.em = emf.createEntityManager();
        return em.createNamedQuery("Libro.findAll").getResultList();
    }

}
