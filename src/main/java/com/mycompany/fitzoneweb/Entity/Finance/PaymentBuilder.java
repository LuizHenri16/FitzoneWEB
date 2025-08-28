package com.mycompany.fitzoneweb.Entity.Finance;

import com.mycompany.fitzoneweb.Entity.Customer.Customer;
import java.time.LocalDate;

public class PaymentBuilder {

    public static Payment newPayment(Customer customer) {
        return new Payment(customer.getLicense(), LocalDate.now(), customer);
    }

}
