package org.example.java_web_ss15_bai1.repository;

import org.example.java_web_ss15_bai1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProductRepository extends JpaRepository<Product, Integer> {

}