package com.mycompany.fitzoneweb.Entity.Customer;

import com.mycompany.fitzoneweb.DTO.CustomerDTO;
import com.mycompany.fitzoneweb.Types.*;
import static com.mycompany.fitzoneweb.Entity.Finance.FinanceController.getLicense;

public class CustomerBuilder {

    public static Customer buildCustomerFromDTO(CustomerDTO customerDTO) {

        return new Customer(
                customerDTO.getCustomerName(),
                new CPF(customerDTO.getCustomerCPF()),
                customerDTO.getCustomerBirthDay(),
                new Email(customerDTO.getEmail()),

                getLicense(customerDTO.getLicense()),

                new CustomerContact(
                        new Phone(customerDTO.getTelephoneNumber()),
                        new Phone(customerDTO.getEmergencyTelephoneNumber())),

                new CustomerAddress(customerDTO.getAddress()),

                new CustomerComplementInformation(customerDTO.getWeight(), customerDTO.getHeight(), customerDTO.getHealthHistory()),
                true
        );
    }
}
