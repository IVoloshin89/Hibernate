package ru.netology.Hibernate.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import ru.netology.Hibernate.model.Customer;

import java.security.PublicKey;
import java.util.List;

@Repository
public class CustomerRepository {

    @PersistenceContext
    private EntityManager entityManager;


    public List<Customer> getPersonsByCity(String city) {
        String query = "SELECT с FROM Customer с WHERE с.city = :city";
        return entityManager.createQuery(query, Customer.class)
                .setParameter("city", city)
                .getResultList();
    }

    public List<Customer> findAll() {
        String query = "SELECT c FROM Customer c";
        return entityManager.createQuery(query, Customer.class)
                .getResultList();
    }

    public Customer findById(Long id) {
        return entityManager.find(Customer.class, id);
    }

    @Transactional
    public Customer save(Customer customer) {
        entityManager.persist(customer);
        return customer;
    }

    @Transactional
    public Customer update(Customer customer) {
        return entityManager.merge(customer);

    }




}
