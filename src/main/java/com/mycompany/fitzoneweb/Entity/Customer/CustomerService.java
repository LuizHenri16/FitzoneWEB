package com.mycompany.fitzoneweb.Entity.Customer;

import com.mycompany.fitzoneweb.DTO.BirthDayDTO;
import com.mycompany.fitzoneweb.DTO.CustomerDTO;
import com.mycompany.fitzoneweb.DTO.UpdateCustomerDTO;
import com.mycompany.fitzoneweb.Interfaces.CustomerServiceInterface;
import com.mycompany.fitzoneweb.Repository.CustomerRepository;
import com.mycompany.fitzoneweb.Types.CPF;
import com.mycompany.fitzoneweb.Types.Email;
import com.mycompany.fitzoneweb.Types.Phone;
import java.util.List;
import static com.mycompany.fitzoneweb.Entity.Finance.FinanceController.getLicense;
import static com.mycompany.fitzoneweb.Entity.Customer.CustomerBuilder.buildCustomerFromDTO;

public class CustomerService implements CustomerServiceInterface {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void post(CustomerDTO customerDTO) {
        Customer customer = buildCustomerFromDTO(customerDTO);

        customer.getCustomerAddress().setCustomer(customer);
        customer.getCustomerContact().setCustomer(customer);
        customer.getCustomerComplementInformation().setCustomer(customer);

        customerRepository.post(customer);
    }

    @Override
    public void update(UpdateCustomerDTO updateCustomerDTO, Long id) {
        Customer existentCustomer = getById(id);

        existentCustomer.updateName(updateCustomerDTO.getCustomerName());
        existentCustomer.updateCPF(new CPF(updateCustomerDTO.getCustomerCPF()));
        existentCustomer.updateEmail(new Email(updateCustomerDTO.getEmail()));
        existentCustomer.updateBirthDay(updateCustomerDTO.getCustomerBirthDay());
        existentCustomer.updateLicenses(getLicense(updateCustomerDTO.getLicense()));

        existentCustomer.updateContact(new CustomerContact(
                new Phone(updateCustomerDTO.getTelephoneNumber()),
                new Phone( updateCustomerDTO.getEmergencyTelephoneNumber())
         ));

        existentCustomer.updateAddress(new CustomerAddress(updateCustomerDTO.getAddress()));
        existentCustomer.updateCustomerComplementInformation(new CustomerComplementInformation(
                updateCustomerDTO.getWeight(),
                updateCustomerDTO.getHeight(),
                updateCustomerDTO.getHealthHistory()));
        existentCustomer.updateStatus(updateCustomerDTO.getStatus());

        customerRepository.update(existentCustomer);
    }

    @Override
    public void delete(Customer customer) {
        customerRepository.delete(customer);
    }

    @Override
    public Customer getById(long id) {
        return customerRepository.getById(id);
    }

    @Override
    public List<Customer> getCustomers() {
        return customerRepository.getCustomers();
    }

    @Override
    public List<BirthDayDTO> getBirthdayCustomer() {
        return customerRepository.getBirthdayCustomer();
    }

    @Override
    public Integer getCountRegisteredCustomers() {
        return customerRepository.getCountRegisteredCustomers();
    }

    @Override
    public Integer getCountRegisteredActiveCustomers() {
        return customerRepository.getCountRegisteredActiveCustomers();
    }
}
