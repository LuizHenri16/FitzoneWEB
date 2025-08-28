package com.mycompany.fitzoneweb.DTO;

import java.time.LocalDate;

public record ExpenseDTO(String description, Double value, LocalDate expenseDate) {
}
