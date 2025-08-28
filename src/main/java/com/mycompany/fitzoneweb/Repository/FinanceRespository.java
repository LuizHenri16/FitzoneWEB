package com.mycompany.fitzoneweb.Repository;

import com.mycompany.fitzoneweb.DTO.PaymenteDTO;
import com.mycompany.fitzoneweb.Entity.Finance.Payment;
import com.mycompany.fitzoneweb.JPA.JPAUtil;
import com.mycompany.fitzoneweb.Entity.Finance.Expense;
import com.mycompany.fitzoneweb.Entity.Finance.License;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FinanceRespository {
    private EntityManager entityManager;

    public void postPayment(Payment payment) {
        entityManager = JPAUtil.getEntityManager();

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(payment);
            entityManager.getTransaction().commit();

        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new PersistenceException("Ocorreu um erro ao adicionar o pagamento!");
        } finally {
            entityManager.close();
        }
    }

    public List<PaymenteDTO> getPayments(LocalDate initialDate, LocalDate finallyDate) {
        entityManager = JPAUtil.getEntityManager();
        List<PaymenteDTO> paymentList = new ArrayList<>();

        try {
            Query query = entityManager.createNativeQuery("SELECT p.lastPayment, c.customerName, l.price, c.customerEmail from Payment as p join Customer as c on p.customerId = c.Id join License as l on p.licenseId = l.Id where lastPayment >= ? AND lastPayment <= ?;");
            query.setParameter(1, initialDate);
            query.setParameter(2, finallyDate);

            List<Object[]> resultados = query.getResultList();

            for (Object[] linha : resultados) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String data = linha[0] instanceof Date ? sdf.format((Date) linha[0]) : (String) linha[0];

                PaymenteDTO dto = new PaymenteDTO(
                        data,
                        (String) linha[1],
                        ((BigDecimal) linha[2]).doubleValue(),
                        (String) linha[3]
                );
                paymentList.add(dto);
            }
            return paymentList;
        } catch (Exception e) {
            throw new EntityNotFoundException("Ocorreu um erro ao exibir os pagamentos");
        }
    }

    public static License getLicense(String license) {

        try (EntityManager staticEntitiManager = JPAUtil.getEntityManager()) {
            TypedQuery<License> query = staticEntitiManager.createQuery(
                    "SELECT l FROM License l where l.license = :license", License.class
            );
            query.setParameter("license", license);
            return query.getSingleResult();

        } catch (NoResultException e) {
            throw new EntityNotFoundException("Matriculas não encontradas");
        }
    }

    public void postExpense(Expense expense) {
        entityManager = JPAUtil.getEntityManager();

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(expense);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new PersistenceException("Erro ao cadastrar a despesa!");
        } finally {
            entityManager.close();
        }
    }

    public List<Expense> getExpenses(LocalDate initialDate, LocalDate finallyDate) {
        entityManager = JPAUtil.getEntityManager();
        List<Expense> expenseList;

        try {
            TypedQuery<Expense> query = entityManager.createQuery(
                    "SELECT d FROM Expense e WHERE e.expenseDate <= :now AND e.expenseDate >= :nowMinus30",
                    Expense.class
            );

            query.setParameter("now", initialDate);
            query.setParameter("nowMinus30", finallyDate);

            expenseList = query.getResultList();

            return expenseList;
        } catch (Exception e) {
            throw new EntityNotFoundException("Despesas não encotradas");
        } finally {
            entityManager.close();
        }
    }
}
