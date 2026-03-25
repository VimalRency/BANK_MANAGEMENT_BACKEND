package com.bank.crudOperations.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import dto.CustomerRequest;
import dto.CustomerResponse;
import com.bank.crudOperations.Entity.entity;
import com.bank.crudOperations.Repository.Repository;

@Service
public class CustomerService {

    @Autowired
    Repository repository;

    public CustomerResponse saveCustomer(CustomerRequest request) {

        entity customer = new entity();

        customer.setName(request.getName());
        customer.setGender(request.getGender());
        customer.setAddress(request.getAddress());
        customer.setPhonenumber(request.getPhonenumber());
        customer.setBalance(request.getBalance());
        customer.setPin(request.getPin());

        entity savedCustomer = repository.save(customer);

        CustomerResponse response = new CustomerResponse();

        response.setId(savedCustomer.getId());
        response.setName(savedCustomer.getName());
        response.setGender(savedCustomer.getGender());
        response.setAddress(savedCustomer.getAddress());
        response.setPhonenumber(savedCustomer.getPhonenumber());
        response.setBalance(savedCustomer.getBalance());
        response.setPin(savedCustomer.getPin());
        return response;
    }
    public List<CustomerResponse> getAllCustomers() {

        return repository.findAll()
                .stream()
                .map(customer -> {
                    CustomerResponse response = new CustomerResponse();

                    response.setId(customer.getId());
                    response.setName(customer.getName());
                    response.setGender(customer.getGender());
                    response.setAddress(customer.getAddress());
                    response.setPhonenumber(customer.getPhonenumber());
                    response.setBalance(customer.getBalance());
                    response.setPin(customer.getPin());
                    
                    return response;
                })
                .toList();
    }
    public CustomerResponse getCustomerById(int id) {

        entity customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        CustomerResponse response = new CustomerResponse();

        response.setId(customer.getId());
        response.setName(customer.getName());
        response.setGender(customer.getGender());
        response.setAddress(customer.getAddress());
        response.setPhonenumber(customer.getPhonenumber());
        response.setBalance(customer.getBalance());

        return response;
    }
    public void deleteCustomer(int id) {
        repository.deleteById(id);
    }
    public CustomerResponse updateCustomer(int id, CustomerRequest request) {

        entity customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setName(request.getName());
        customer.setGender(request.getGender());
        customer.setAddress(request.getAddress());
        customer.setPhonenumber(request.getPhonenumber());
        customer.setBalance(request.getBalance());

        entity updated = repository.save(customer);

        CustomerResponse response = new CustomerResponse();

        response.setId(updated.getId());
        response.setName(updated.getName());
        response.setGender(updated.getGender());
        response.setAddress(updated.getAddress());
        response.setPhonenumber(updated.getPhonenumber());
        response.setBalance(updated.getBalance());

        return response;
    }
    private CustomerResponse mapToResponse(entity customer) {

        CustomerResponse response = new CustomerResponse();

        response.setId(customer.getId());
        response.setName(customer.getName());
        response.setGender(customer.getGender());
        response.setAddress(customer.getAddress());
        response.setPhonenumber(customer.getPhonenumber());
        response.setBalance(customer.getBalance());
        response.setPin(customer.getPin());

        return response;
    }
    public CustomerResponse deposit(int id, double amount) {

        entity customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setBalance(customer.getBalance() + amount);

        entity updated = repository.save(customer);

        return mapToResponse(updated);
    }
    public CustomerResponse withdraw(int id, double amount) {

        entity customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (customer.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        customer.setBalance(customer.getBalance() - amount);

        entity updated = repository.save(customer);

        return mapToResponse(updated);
    }
    public CustomerResponse login(String name, String pin) {

        System.out.println("DEBUG NAME: " + name);
        System.out.println("DEBUG PIN: " + pin);

        entity customer = repository.findByNameAndPin(name, pin)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        return mapToResponse(customer);
    }
    public CustomerResponse checkBalance(int id) {

        entity customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        return mapToResponse(customer);
    }
}