package com.mycompany.fitzoneweb.Repository;

import com.mycompany.fitzoneweb.Entity.Customer.Customer;
import com.mycompany.fitzoneweb.DTO.BirthDayDTO;
import com.mycompany.fitzoneweb.Interfaces.CustomerServiceInterface;
import com.mycompany.fitzoneweb.JPA.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.Query;

import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {
    private EntityManager entityManager;

    public CustomerRepository() {
    }

    public void post(Customer customer) {
        entityManager = JPAUtil.getEntityManager();

        try  {
            entityManager.getTransaction().begin();
            entityManager.persist(customer);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao cadastrar o cliente");
        }
    }

    public void update(Customer customer) {
        entityManager = JPAUtil.getEntityManager();

        try  {
            entityManager.getTransaction().begin();
            entityManager.merge(customer);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            throw new PersistenceException("Erro ao atualizar os dados");
        }
    }

    public void delete(Customer customer) {
        entityManager = JPAUtil.getEntityManager();

        try {
            Customer customerManagedInSession = entityManager.merge(customer);

            entityManager.getTransaction().begin();
            entityManager.remove(customerManagedInSession);
            entityManager.getTransaction().commit();

        } catch (PersistenceException e) {
            entityManager.getTransaction().rollback();
            throw new EntityNotFoundException("Usuário não encontrado, pode já ter sido excluído");
        } finally {
            JPAUtil.close();
        }
    }

    public Customer getById(long id) {
        entityManager = JPAUtil.getEntityManager();

        try {
            return entityManager.find(Customer.class, id);
        } catch (PersistenceException e) {
            throw new EntityNotFoundException("Usuário não encontrado");
        } finally {
            JPAUtil.close();
        }
    }

    public List<Customer> getCustomers() {
        entityManager = JPAUtil.getEntityManager();
        List<Customer> customersList;

        try {
            Query query = entityManager.createQuery("SELECT c FROM Customer c LEFT JOIN FETCH c.customerContact LEFT JOIN FETCH c.customerAddress LEFT JOIN FETCH c.customerComplementInformation");
            customersList = query.getResultList();
            return customersList;
        } catch (PersistenceException e) {
            e.printStackTrace();
            throw new EntityNotFoundException("Usuários não foram econtrados, verifique a base de dados");
        } finally {
            entityManager.close();
        }
    }

    public List<BirthDayDTO> getBirthdayCustomer() {
        entityManager = JPAUtil.getEntityManager();
        List<BirthDayDTO> birthDayList = new ArrayList<>();

        try {
            Query consulta = entityManager.createNativeQuery("SELECT customerName FROM Customer WHERE DAY(customerBirthDay) = DAY(CURDATE()) AND MONTH(customerBirthDay) = MONTH(CURDATE())");
            List<Object> objects = consulta.getResultList();

            for (Object obj : objects) {
                BirthDayDTO aniversariante = new BirthDayDTO((String)obj);

                birthDayList.add(aniversariante);
            }

            return birthDayList;
        } catch (Exception e) {
            throw new EntityNotFoundException("Não possui aniversáriantes hoje");
        } finally {
            entityManager.close();
        }
    }

    public Integer getCountRegisteredCustomers() {
        entityManager = JPAUtil.getEntityManager();

        try {
            Query registeredCustomerCount = entityManager.createNativeQuery("SELECT COUNT(*) FROM Customer");

            return Integer.parseInt(String.valueOf(registeredCustomerCount.getSingleResult()));
        } catch (PersistenceException e) {
            throw new EntityNotFoundException("Não foi achado clientes cadastrados");
        } finally {
            entityManager.close();
        }
    }

    public Integer getCountRegisteredActiveCustomers() {
        entityManager = JPAUtil.getEntityManager();

        try {
            Query registeredActiveCustomerCount = entityManager.createNativeQuery("SELECT COUNT(*) FROM Customer where status = true");

            return Integer.parseInt(String.valueOf(registeredActiveCustomerCount.getSingleResult()));
        } catch (PersistenceException e) {
            throw new EntityNotFoundException("Não foi achado clientes cadastrados");
        } finally {
            entityManager.close();
        }
    }
}
