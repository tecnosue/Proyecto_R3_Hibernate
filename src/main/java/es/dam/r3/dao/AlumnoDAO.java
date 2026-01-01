package es.dam.r3.dao;

import es.dam.r3.entity.Alumno;
import es.dam.r3.util.JPAUtil;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import java.util.List;

public class AlumnoDAO {
    
    /**
     * Lista todos los alumnos con sus módulos (evita N+1 con JOIN FETCH)
     */
    public List<Alumno> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT DISTINCT a FROM Alumno a LEFT JOIN FETCH a.modulos", Alumno.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Busca un alumno por su ID
     */
    public Alumno buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Alumno.class, id);
        } finally {
            em.close();
        }
    }
    
    /**
     * Guarda un nuevo alumno (INSERT)
     */
    public void guardar(Alumno alumno) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (alumno.getId() == null) {
                em.persist(alumno);
            } 
            else {
                em.merge(alumno);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    /**
     * Elimina un alumno por su ID (DELETE)
     */
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Alumno alumno = em.find(Alumno.class, id);
            if (alumno != null) {
                em.remove(alumno);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Actualiza un alumno existente (UPDATE)
     */
    public Alumno actualizar(Alumno alumno) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Alumno actualizado = em.merge(alumno);
            tx.commit();
            return actualizado;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
}