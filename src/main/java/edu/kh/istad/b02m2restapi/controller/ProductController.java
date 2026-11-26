package edu.kh.istad.b02m2restapi.controller;

import edu.kh.istad.b02m2restapi.model.Product;
import edu.kh.istad.b02m2restapi.service.ProductServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor

public class ProductController {

    private final ProductServices productServices;

    @GetMapping
    public List<Product> getAll() {
        return productServices.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Integer id) {

        return productServices.getById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        productServices.deleteById(id);
    }

    @PostMapping
    public Product insert(@RequestBody Product product) {

        return productServices.insert(product);
    }

}
