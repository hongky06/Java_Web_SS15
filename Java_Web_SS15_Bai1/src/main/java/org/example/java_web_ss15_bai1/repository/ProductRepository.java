package org.example.java_web_ss15_bai1.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.example.java_web_ss15_bai1.entity.Product;

import java.util.List;

@Repository
public class ProductRepository {

    @PersistenceContext
    private EntityManager em;

    public List<Product> findAll() {
        return em.createQuery("FROM Product", Product.class)
                .getResultList();
    }

    public Product findById(Integer id) {
        return em.find(Product.class, id);
    }


}