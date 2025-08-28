package com.mycompany.fitzoneweb.Repository;

import com.mycompany.fitzoneweb.DTO.LoginDTO;
import com.mycompany.fitzoneweb.Entity.User.User;
import com.mycompany.fitzoneweb.JPA.JPAUtil;
import jakarta.persistence.*;

import java.util.List;

public class UserRepository {

    private static EntityManager entityManager;

    public User login(String username, String password) {
        entityManager = JPAUtil.getEntityManager();

        try {
            TypedQuery<User> query = entityManager.createQuery("SELECT u FROM User u where u.username = :username AND u.password = :password", User.class);
            query.setParameter("username", username);
            query.setParameter("password", password);

            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            JPAUtil.close();
        }
    }

    public void post(User user) {
        entityManager = JPAUtil.getEntityManager();

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(user);
            entityManager.getTransaction().commit();

        } catch (PersistenceException e) {
            entityManager.getTransaction().rollback();
            throw new PersistenceException("Erro ao cadastrar o usuário");
        }
    }

    public List<User> getUsers() {
        entityManager = JPAUtil.getEntityManager();
        List<User> userList = null;

        try {
            Query query = entityManager.createQuery("SELECT u from User u");
            userList = query.getResultList();

            return userList;

        } catch (PersistenceException e) {
            throw new EntityNotFoundException("Não foi possível achar usuários!");
        } finally {
            entityManager.close();
        }
    }

    public void deleteUser(Long id) {
        entityManager = JPAUtil.getEntityManager();

        try {
            User user = entityManager.find(User.class, id);

            entityManager.getTransaction().begin();
            entityManager.remove(user);
            entityManager.getTransaction().commit();

        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new PersistenceException("Erro ao excluir usuário!");
        } finally {
            entityManager.close();
        }
    }

}
