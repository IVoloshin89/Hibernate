package ru.netology.Hibernate.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.netology.Hibernate.model.Customer;
import ru.netology.Hibernate.repository.CustomerJpaRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customer")
public class CustomerJPAController {

    private CustomerJpaRepository customerJpaRepository;

    @Autowired
    public CustomerJPAController(CustomerJpaRepository customerJpaRepository) {
        this.customerJpaRepository = customerJpaRepository;
    }

    @PostMapping("/save")
    public Customer create(@RequestBody Customer customer) {
        return customerJpaRepository.save(customer);
    }

    @GetMapping("/all")
    public List<Customer> findAllCustomer() {
        return customerJpaRepository.findAll();
    }

    @GetMapping("/age-less-than/{age}")
    public List<Customer> getCustomerYoungerThan(@PathVariable Integer age) {
        return customerJpaRepository.findByAgeLessThanOrderByAgeAsc(age);
    }

    @GetMapping("/findByCity")
    public List<Customer> findAllByCity(@RequestParam String city) {
        return customerJpaRepository.findByCity(city);
    }

    @GetMapping("/name-surname")
    public Optional<Customer> findByNameAndSurname(@RequestParam String name, @RequestParam String surname) {
        return customerJpaRepository.findByNameAndSurname(name, surname);
    }
}
