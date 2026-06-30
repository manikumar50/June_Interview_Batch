package com.example.learnSpringJPA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController
{
    @Autowired
    private ProductRepository repository;

    @GetMapping("/products")
    public List<Product> products()
    {
        return repository.findAll();
    }

    @GetMapping("/product1")
    public Product getByName(@RequestParam String name)
    {
        return repository.findByName(name).get();
    }

    @GetMapping("/product2")
    public List<Product> products(@RequestParam int price)
    {
        return repository.readByPrice(price);
    }

    @GetMapping("/product3")
    public List<Product> products(@RequestParam String category)
    {
        return repository.getByCategory(category);
    }

    @GetMapping("/count/{category}")
    public List<Product> countByCategory(@PathVariable String category)
    {
//        return repository.countByCategory(category);
        return repository.findByCategoryOrderByPriceAsc(category);
    }


}