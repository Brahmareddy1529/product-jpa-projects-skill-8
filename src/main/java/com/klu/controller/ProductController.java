package com.klu.controller;

import com.klu.model.Product;
import com.klu.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        return service.save(product);
    }

    // READ
    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/name/{name}")
    public Product byName(@PathVariable String name) {
        return service.getByName(name);
    }

    // FILTER
    @GetMapping("/filter")
    public List<Product> between(@RequestParam double min,
                                 @RequestParam double max) {
        return service.getBetween(min, max);
    }

    // EXISTS
    @GetMapping("/exists/{name}")
    public boolean exists(@PathVariable String name) {
        return service.exists(name);
    }

    // COUNT
    @GetMapping("/count/{category}")
    public long count(@PathVariable String category) {
        return service.count(category);
    }

    // DELETE
    @DeleteMapping("/delete/{name}")
    public String delete(@PathVariable String name) {
        service.delete(name);
        return "Deleted successfully";
    }

    // SORT
    @GetMapping("/sorted")
    public List<Product> sorted() {
        return service.getSorted();
    }
}