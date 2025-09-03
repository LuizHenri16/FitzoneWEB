package com.mycompany.fitzoneweb;

import com.mycompany.fitzoneweb.DTO.CustomerDTO;
import com.mycompany.fitzoneweb.Entity.Customer.Customer;
import com.mycompany.fitzoneweb.Entity.Customer.CustomerController;
import com.mycompany.fitzoneweb.Entity.Customer.CustomerService;
import com.mycompany.fitzoneweb.Repository.CustomerRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FitzoneWeb {

    public static void main(String[] args) {
        //CustomerRepository customerRepository = new CustomerRepository();
        //CustomerService customerService = new CustomerService(customerRepository);
        //CustomerController customerController = new CustomerController(customerService);

        //Cadastrar Novo Customer
        //CustomerDTO customerDTO = new CustomerDTO("Mario Carlos Santana", "911.546.210-22", LocalDate.parse("10/01/2013", DateTimeFormatter.ofPattern("dd/MM/yyyy")), "maria@gmail.com", "Mensal", "(71) 93232-3232", "(71) 93232-3132", "endereço ",80.22, 1.70, "tudo de ruim");
        //customerController.post(customerDTO); Funcionando

        //Customer customer = customerController.getById(12);  //Funcionando
        //System.out.println(customer.getCPF());

        //List<Customer> listaCustomers = customerController.getCustomers(); // Funcionando
        //System.out.println(listaCustomers.get(1).getEmail());

        //Integer totalAlunos = customerController.getCountRegisteredCustomers(); // Funcionando
        //System.out.println(totalAlunos);

        //customerController.delete(9);  Funcionando
    }
}
