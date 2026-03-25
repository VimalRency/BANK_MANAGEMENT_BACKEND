package com.bank.crudOperations.Controller;
import java.util.List;
import dto.CustomerRequest;
import dto.CustomerResponse;
import dto.TransactionRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.crudOperations.Service.CustomerService;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    CustomerService service;

    @PostMapping ("/add")
    public CustomerResponse addCustomer(@RequestBody CustomerRequest request) {
        return service.saveCustomer(request);
    }
 // GET ALL
    @GetMapping("/all")
    public List<CustomerResponse> getAllCustomers() {
        return service.getAllCustomers();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public CustomerResponse getCustomerById(@PathVariable int id) {
        return service.getCustomerById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public CustomerResponse updateCustomer(
            @PathVariable int id,
            @RequestBody CustomerRequest request) {

        return service.updateCustomer(id, request);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable int id) {
        service.deleteCustomer(id);
        return "Customer deleted successfully";
    }
    @PutMapping("/deposit/{id}")
    public CustomerResponse deposit(
            @PathVariable int id,
            @RequestBody TransactionRequest request) {

        return service.deposit(id, request.getAmount());
    }
    @PutMapping("/withdraw/{id}")
    public CustomerResponse withdraw(
            @PathVariable int id,
            @RequestBody TransactionRequest request) {

        return service.withdraw(id, request.getAmount());
    }
    @PostMapping("/login")
    public CustomerResponse login(@RequestBody CustomerRequest request) {
        return service.login(request.getName(), request.getPin());
    }
    
}