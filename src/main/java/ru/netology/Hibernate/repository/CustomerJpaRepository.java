package ru.netology.Hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.netology.Hibernate.model.Customer;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerJpaRepository extends JpaRepository<Customer, Long>, CrudRepository<Customer, Long> {

    List<Customer> findByCity(String city);
    List<Customer> findByAgeLessThanOrderByAgeAsc(Integer age);
    Optional <Customer> findByNameAndSurname(String name, String surname);
}
