package Controladores;

import Modelos.Categoria;
import java.util.ArrayList;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import java.util.List;

public class Ctrl_Categorias {

    private EntityManagerFactory emf;
    private EntityManager em;
    private List<Categoria> listacategorias;
    private Query query;

    public Ctrl_Categorias(EntityManagerFactory emf) {
        this.emf = emf;
    }

    // Alta
    public void alta(Categoria categoria) {
        em = emf.createEntityManager();
        if(em == null){
            return;
        }
        try {
            em.getTransaction().begin();
            em.persist(categoria);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    // Baja
    public void baja(Categoria categoria) {
        em = emf.createEntityManager();
        if(em == null){
            return;
        }
        try {
            Categoria c = em.find(Categoria.class, categoria.getIdCategoria());
            if (c == null) {
                return;
            }

            em.getTransaction().begin();
            em.remove(c);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    
     //consultar
    public List<Categoria> buscarPorNombre(String nombre) {
        em = emf.createEntityManager();
        if(em == null){
            return null;
        }
        Query query = em.createNamedQuery("Categoria.findByNomCategoria");
        query.setParameter("nomCategoria", "%" + nombre + "%");
        listacategorias = query.getResultList();
        em.close();
        return listacategorias;

    }

   // Busca
    public Categoria buscarcategoriaPorNombre(String nombre) {
        em = emf.createEntityManager();
        if(em == null){
            return null;
        }
        try {
            query = em.createNamedQuery("Categoria.findByNomCategoria");
            query.setParameter("nomCategoria", nombre);
            return (Categoria) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    // 
    public boolean existeCategoriaConNombre(String nombre) {
    em = emf.createEntityManager();
    try {
        Query query = em.createQuery("SELECT COUNT(c) FROM Categoria c WHERE c.nomCategoria = :nombre");
        query.setParameter("nombre", nombre);
        Long numero = (Long) query.getSingleResult();
        return numero > 0; 
    } finally {
        em.close();
    }
}

    
    // Listar
    public List<Categoria> listar() {
        em = emf.createEntityManager();
        if(em == null){
            return null;
        }
        return em.createNamedQuery("Categoria.findAll").getResultList();

    }
    //modificar
    public void modificarNombreCategoria(int id, String nuevoNombre){
        em = emf.createEntityManager();
        if(em == null){
            return;
        }
        em.getTransaction().begin();
        Categoria c = em.find(Categoria.class, id);
        c.setNomCategoria(nuevoNombre);
        em.merge(c);
        em.getTransaction().commit();
        em.close();
        
    }

    //
    public boolean tieneLibrosAsociados(Categoria c) {
        em = emf.createEntityManager();
        if(em == null){
            return false;
        }
        try {
            Query query = em.createNamedQuery("Categoria.contarLibros");
            query.setParameter("idCategoria", c.getIdCategoria());
            Long count = (Long) query.getSingleResult();
            return count > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }
}
