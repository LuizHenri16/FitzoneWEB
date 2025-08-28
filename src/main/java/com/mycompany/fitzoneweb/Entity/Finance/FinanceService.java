package com.mycompany.fitzoneweb.Entity.Finance;

import com.mycompany.fitzoneweb.DTO.ExpenseDTO;
import com.mycompany.fitzoneweb.DTO.CustomerIdDTO;
import com.mycompany.fitzoneweb.DTO.PaymenteDTO;
import com.mycompany.fitzoneweb.Entity.Customer.Customer;
import com.mycompany.fitzoneweb.Repository.FinanceRespository;
import java.time.LocalDate;
import java.util.List;
import static com.mycompany.fitzoneweb.Entity.Finance.ExpenseBuilder.fromDTOtoExpense;
import static com.mycompany.fitzoneweb.Entity.Finance.PaymentBuilder.newPayment;
import static com.mycompany.fitzoneweb.Repository.FinanceRespository.getLicense;

public class FinanceService {

    private final FinanceRespository financeRespository;

    public FinanceService(FinanceRespository financeRespository) {
        this.financeRespository = financeRespository;
    }

    public void postPayment(Customer customer) {
            financeRespository.postPayment(newPayment(customer));
    }

    public List<PaymenteDTO> getPayments() {
        return financeRespository.getPayments(LocalDate.now().minusDays(30), LocalDate.now());
    }

    public void postExpense(ExpenseDTO expenseDTO) {
        Expense expense = fromDTOtoExpense(expenseDTO);
        financeRespository.postExpense(expense);
    }

    public List<Expense> getExpense() {
        return financeRespository.getExpenses(LocalDate.now(), LocalDate.now().minusDays(30));
    }

    public static License getLicenseService(String license) {
        return getLicense(license);
    }
}
