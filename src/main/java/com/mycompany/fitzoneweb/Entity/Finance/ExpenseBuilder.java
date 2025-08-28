package com.mycompany.fitzoneweb.Entity.Finance;

import com.mycompany.fitzoneweb.DTO.ExpenseDTO;

public class ExpenseBuilder {

    public static Expense fromDTOtoExpense(ExpenseDTO expenseDTO) {
        validate(expenseDTO);

        return new Expense(
                expenseDTO.description(),
                expenseDTO.value(),
                expenseDTO.expenseDate()
        );
    }

    private static void validate(ExpenseDTO expenseDTO) {
        if (expenseDTO.description() == null) {
            throw new IllegalArgumentException("");
        }

        if (expenseDTO.value() == null) {
            throw new IllegalArgumentException("");
        }

        if (expenseDTO.expenseDate() == null) {
            throw new IllegalArgumentException("");
        }
    }
}
