package com.mycompany.fitzoneweb.Entity.Customer;

import com.mycompany.fitzoneweb.DTO.BirthDayDTO;
import com.mycompany.fitzoneweb.DTO.CustomerDTO;
import com.mycompany.fitzoneweb.DTO.UpdateCustomerDTO;

import java.util.List;

public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    public void post(CustomerDTO customerDTO) {
        customerService.post(customerDTO);
    }

    public void update(UpdateCustomerDTO updateCustomerDTO, Long id) {
        customerService.update(updateCustomerDTO, id);
    }

    public void delete(long id) {
        customerService.delete(customerService.getById(id));
    }

    public Customer getById(long id) {
        return customerService.getById(id);
    }

    public List<Customer> getCustomers() {
        return customerService.getCustomers();
    }

    public List<BirthDayDTO> getBirthdayCustomer() {
        return customerService.getBirthdayCustomer();
    }

    public Integer getCountRegisteredCustomers() {
        return customerService.getCountRegisteredCustomers();
    }

    public Integer getCountRegisteredActiveCustomers() {
        return customerService.getCountRegisteredActiveCustomers();
    }
}
