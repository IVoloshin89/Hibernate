package ru.netology.Hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.netology.Hibernate.model.Customer;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerJpaRepository extends JpaRepository<Customer, Long>, CrudRepository<Customer, Long> {

//    List<Customer> findByCity(String city);
//    List<Customer> findByAgeLessThanOrderByAgeAsc(Integer age);
//    Optional <Customer> findByNameAndSurname(String name, String surname);

    @Query("SELECT c from Customer c where c.city = :city")
    List<Customer> findCustomerByCity(String city);

    @Query("select c from Customer c " +
            "where c.age < :age " +
            "order by age asc")
    List<Customer> findByAge(Integer age);

    @Query("select c from Customer c " +
            "where (c.name = :name) and (c.surname=:surname)")
    Optional<Customer> findByNameSurname(String name, String surname);


}
