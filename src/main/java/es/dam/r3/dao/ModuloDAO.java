package es.dam.r3.dao;

import es.dam.r3.entity.Modulo;
import es.dam.r3.util.JPAUtil;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import java.util.List;
/**
 * DAO para operaciones CRUD de Modulo.
 * Utiliza JPQL (sin SQL directo).
 */
public class ModuloDAO {
    
    /**
     * Lista todos los módulos
     */
    public List<Modulo> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM Modulo", Modulo.class).getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Busca un módulo por su ID
     * 
     */
    public Modulo buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Modulo.class, id);
        } finally {
            em.close();
        }
    }
    
    /**
     * Guarda un nuevo módulo (INSERT)
     */
    public void guardar(Modulo modulo) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(modulo);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Actualiza un módulo existente (UPDATE)
     */
    public Modulo actualizar(Modulo modulo) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Modulo actualizado = em.merge(modulo);
            tx.commit();
            return actualizado;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    /**
     * Elimina un módulo por su ID (DELETE)
     */
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Modulo modulo = em.find(Modulo.class, id);
            if (modulo != null) {
                em.remove(modulo);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}