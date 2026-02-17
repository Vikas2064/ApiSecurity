package com.security.api.demo.service;

import com.security.api.demo.dto.CustomerRequestDto;
import com.security.api.demo.dto.CustomerResponseDto;
import com.security.api.demo.model.Customer;
import com.security.api.demo.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    
    public List<CustomerResponseDto> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream()
                .map(customer -> new CustomerResponseDto(customer.getUsername() ,customer.getFirstName(), customer.getLastName(), customer.getMobileNumber(), customer.getEmail(),customer.getRoles()))
                .toList();
    }

    public CustomerResponseDto getCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        return new CustomerResponseDto(customer.getUsername(),customer.getFirstName(), customer.getLastName(), customer.getMobileNumber(), customer.getEmail() ,customer.getRoles());
    }
    
    public CustomerResponseDto getCustomerByEmail(String email) {
        Customer customer = customerRepository.findByEmail(email);
        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }
        return new CustomerResponseDto(customer.getUsername() ,customer.getFirstName(), customer.getLastName(), customer.getMobileNumber(), customer.getEmail(),customer.getRoles());
    }
    
    public CustomerResponseDto createCustomer(CustomerRequestDto customerdto) {
        Customer customer = new Customer();
        customer.setUsername(customerdto.getUsername());
        customer.setFirstName(customerdto.getFirstName());
        customer.setLastName(customerdto.getLastName());
        customer.setMobileNumber(customerdto.getMobileNumber());
        customer.setEmail(customerdto.getEmail());
        customer.setRoles(customerdto.getRoles());
        
        Customer savedCustomer = customerRepository.save(customer);
        return new CustomerResponseDto(savedCustomer.getUsername(),savedCustomer.getFirstName(), savedCustomer.getLastName(), savedCustomer.getMobileNumber(), savedCustomer.getEmail(),savedCustomer.getRoles());
    }
    
    public CustomerResponseDto deleteCustomer(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        customerRepository.delete(customer);
        return new CustomerResponseDto(customer.getUsername(),customer.getFirstName(), customer.getLastName(), customer.getMobileNumber(), customer.getEmail(),customer.getRoles());
    }   
    
    

}
