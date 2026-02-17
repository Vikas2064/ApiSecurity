package com.security.api.demo.controller;

import com.security.api.demo.dto.CustomerRequestDto;
import com.security.api.demo.dto.CustomerResponseDto;
import com.security.api.demo.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public String getCustomre(){

        return "Welcome to Spring JWT Session";
    }
    @PostMapping("/register")
    public ResponseEntity<CustomerResponseDto> createCustomer(@RequestBody CustomerRequestDto customerdto) {
        CustomerResponseDto customer = customerService.createCustomer(customerdto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(customer);
    }


    @GetMapping("/getCustomer")
    public ResponseEntity<CustomerResponseDto> getCustomer(@RequestParam String id){
        CustomerResponseDto customerdto = customerService.getCustomerById(Long.parseLong(id));
        return ResponseEntity.status(HttpStatus.OK).body(customerdto);
    }

}
