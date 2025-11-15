package ru.netology.Hibernate.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.netology.Hibernate.model.Customer;
import ru.netology.Hibernate.repository.CustomerRepository;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class CustomerController {

    private CustomerRepository customerRepository;

    @Autowired
    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/test")
    public String test(){
        return "Hello from app";
    }

    @GetMapping("/by-city")
    public List<Customer> getByCity(@RequestParam String city){
        return customerRepository.getPersonsByCity(city);
    }

    @GetMapping("/all")
    public List<Customer> findAll(){
        return customerRepository.findAll();
    }
}
