package earth.tobi.urlshortener.database;

import earth.tobi.urlshortener.hibernate.HibernateConnector;
import earth.tobi.urlshortener.model.Url;
import jakarta.persistence.EntityManager;

import java.util.List;

public class UrlDAO {

    // CREATE
    public Url create(Url url) {
        EntityManager em = HibernateConnector.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(url);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
        return url;
    }

    // READ ALL
    public List<Url> readAll() {
        EntityManager em = HibernateConnector.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT u FROM Url u", Url.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // READ BY ID
    public Url readById(String name) {
        EntityManager em = HibernateConnector.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Url.class, name);
        } finally {
            em.close();
        }
    }

    // UPDATE
    public Url update(Url url) {
        EntityManager em = HibernateConnector.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Url merged = em.merge(url);
            em.getTransaction().commit();
            return merged;
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    // DELETE BY ID
    public void deleteById(String name) {
        EntityManager em = HibernateConnector.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Url url = em.find(Url.class, name);
            if (url != null) {
                em.remove(url);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}