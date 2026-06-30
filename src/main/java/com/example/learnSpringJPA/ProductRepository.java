package com.example.learnSpringJPA;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository
        extends JpaRepository<Product,Integer>
{
    Optional<Product> findByName(String name);// select * from product where name = ?
     List<Product> readByPrice(int price);// select * from product where price = ?
     List<Product> getByCategory(String category);// select * from product where category = ?
    long countByCategory(String category);// select count(*) from product where category = ?;
    List<Product> findByCategoryOrderByPriceAsc(String category);// select * from where category = ? order by price = ?
}