package com.mycompany.fitzoneweb.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PaymenteDTO(String lastPayment, String customerName, Double licensePrice, String customerEmail) {
}
