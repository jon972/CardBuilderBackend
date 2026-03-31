package hage.jonathan.cardbuilder.respositories;

import hage.jonathan.cardbuilder.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class LoginRepository {

    @PersistenceContext
    private EntityManager em;

    public User findByUsername(String username) {
        return em.createQuery("select u from User u where u.username = :username", User.class)
            .setParameter("username", username)
            .getSingleResultOrNull();
    }

    public boolean existsByUsername(String username) {
        Long count = em.createQuery("select count(u) from User u where u.username = :username", Long.class)
            .setParameter("username", username)
            .getSingleResult();
        return count > 0;
    }

    public User save(User user) {
        em.persist(user);
        return user;
    }
}
