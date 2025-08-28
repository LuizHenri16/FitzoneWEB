package com.mycompany.fitzoneweb.Interfaces;

import com.mycompany.fitzoneweb.DTO.CustomerDTO;
import com.mycompany.fitzoneweb.DTO.UpdateCustomerDTO;
import com.mycompany.fitzoneweb.Entity.Customer.Customer;
import com.mycompany.fitzoneweb.DTO.BirthDayDTO;

import java.util.List;

public interface CustomerServiceInterface {
     void post(CustomerDTO customer);
     void update(UpdateCustomerDTO customer, Long id);
     void delete(Customer customer);
     Customer getById(long id);
     List<Customer> getCustomers();
     List<BirthDayDTO> getBirthdayCustomer();
     Integer getCountRegisteredCustomers();
     Integer getCountRegisteredActiveCustomers();
}
