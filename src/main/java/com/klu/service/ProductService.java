package com.klu.service;

import com.klu.model.Product;
import com.klu.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public Product getByName(String name) {
        return repo.findByName(name);
    }

    public List<Product> getByCategoryAndPrice(String category, double price) {
        return repo.findByCategoryAndPriceGreaterThan(category, price);
    }

    public List<Product> getBetween(double min, double max) {
        return repo.findByPriceBetween(min, max);
    }

    public boolean exists(String name) {
        return repo.existsByName(name);
    }

    public long count(String category) {
        return repo.countByCategory(category);
    }

    public void delete(String name) {
        repo.deleteByName(name);
    }

    public List<Product> getSorted() {
        return repo.sortByPrice();
    }

    public Product save(Product product) {
        return repo.save(product);
    }
}