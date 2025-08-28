package com.mycompany.fitzoneweb.Entity.Customer;
import com.mycompany.fitzoneweb.Entity.Finance.License;
import com.mycompany.fitzoneweb.Entity.Finance.Payment;
import com.mycompany.fitzoneweb.Types.*;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String customerName;

    @Embedded
    private CPF customerCPF;

    private LocalDate customerBirthDay;

    @Embedded
    private Email customerEmail;

    @ManyToOne
    @JoinColumn(name = "licenseId", nullable = false)
    private License license;

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private CustomerContact customerContact;

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private CustomerAddress customerAddress;

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private CustomerComplementInformation customerComplementInformation;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Payment> payment;


    private boolean status;

    public Customer() {
    }

    public Customer(String customerName, CPF customerCPF, LocalDate customerBirthDay, Email email, License license, CustomerContact customerContact, CustomerAddress customerAddress, CustomerComplementInformation customerComplementInformation, boolean status) {

        if (customerName == null || customerName.trim().isBlank()) {
            throw new IllegalArgumentException("Nome do cliente inválido ou vazio!");
        }
        this.customerName = customerName;
        this.customerCPF = customerCPF;

        if (customerBirthDay == null || customerBirthDay.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data de nascimento inválida!");
        }

        this.customerBirthDay = customerBirthDay;
        this.customerEmail = email;
        this.license = license;
        this.customerContact = customerContact;
        this.customerAddress = customerAddress;
        this.customerComplementInformation = customerComplementInformation;
        this.status = status;
    }

    public CustomerContact getCustomerContact() {
        return customerContact;
    }

    public CustomerAddress getCustomerAddress() {
        return customerAddress;
    }

    public CustomerComplementInformation getCustomerComplementInformation() {
        return customerComplementInformation;
    }

    public void updateName(String name) {
        this.customerName = name;
    }

    public void updateCPF(CPF newCPF) {
        this.customerCPF = newCPF;
    }

    public void updateEmail(Email newEmail) {
        this.customerEmail = newEmail;
    }

    public void updateBirthDay(LocalDate newBirthDay) {
        this.customerBirthDay = newBirthDay;
    }

    public void updateLicenses(License newLicense) {
        this.license = newLicense;
    }

    public void updateContact(CustomerContact customerContact) {
        this.customerContact = customerContact;
    }

    public void updateAddress(CustomerAddress customerAddress) {
        this.customerAddress = customerAddress;
    }

    public void updateCustomerComplementInformation(CustomerComplementInformation customerComplementInformation) {
        this.customerComplementInformation = customerComplementInformation;
    }

    public void updateStatus(String status) {
        if (status.equals("Ativo")) {
           this.status = true;
        } else {
            this.status = false;
        }
    }

    public String getName() {
        return customerName;
    }

    public LocalDate getCustomerBirthDay() {
        return customerBirthDay;
    }

    public String getCPF() {
        return customerCPF.getCustomerCPF();
    }

    public String getTelephoneNumber() {
        return customerContact.getTelephoneValue();
    }

    public String getEmergencyTelephoneNumber() {
        return customerContact.getEmergencyTelephoneValue();
    }

    public String getEmail() {
        return customerEmail.getCustomerEmail();
    }

    public String getAddress() {
        return customerAddress.getAddress();
    }

    public Double getHeith() {
        return customerComplementInformation.getHeight();
    }

    public String getHealthHistory() {
        return customerComplementInformation.getHealthHistory();
    }

    public LocalDate getLastPayment() {
        for (Payment payment : payment) {
            return payment.getLastPayment();
        };
        return null;
    }

    public License getLicense() { return license; }

    public String getStatus() {
        return status ? "Ativo" : "Inativo";
    }
}
