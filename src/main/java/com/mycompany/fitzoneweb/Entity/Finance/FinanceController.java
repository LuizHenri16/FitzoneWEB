package com.mycompany.fitzoneweb.Entity.Finance;

import com.mycompany.fitzoneweb.DTO.ExpenseDTO;
import com.mycompany.fitzoneweb.DTO.CustomerIdDTO;
import com.mycompany.fitzoneweb.DTO.PaymenteDTO;
import com.mycompany.fitzoneweb.Entity.Customer.CustomerController;

import java.util.List;

import static com.mycompany.fitzoneweb.Entity.Finance.FinanceService.getLicenseService;

public class FinanceController {

    private final FinanceService financeService;
    private final CustomerController customerController;

    public FinanceController(FinanceService financeService, CustomerController customerController) {
        this.financeService = financeService;
        this.customerController = customerController;
    }

    public void postPayment(CustomerIdDTO paymentDTO) {
        financeService.postPayment(customerController.getById(paymentDTO.id()));
    }

    public List<PaymenteDTO> getPayments() {
        return financeService.getPayments();
    }

    public static License getLicense(String license) {
        return getLicenseService(license);
    }

    public void postExpense(ExpenseDTO expense) {
        financeService.postExpense(expense);
    }

    public List<Expense> getExpense() {
        return financeService.getExpense();
    }
}
