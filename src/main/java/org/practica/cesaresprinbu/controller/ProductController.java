package org.practica.cesaresprinbu.controller;

import org.practica.cesaresprinbu.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static List<Product> products = new ArrayList<>();
    private static Long nextId = 1L;

    static {
        products.add(new Product(nextId++, "Laptop", 1200.00));
        products.add(new Product(nextId++, "Mouse", 25.00));
        products.add(new Product(nextId++, "Teclado Mecánico", 90.00));
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return products;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        for(Product p: products){
            if(p.getId().equals(id)){
                return p;
            }
        }
        return null;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product newProduct){
        newProduct.setId(nextId++);
        products.add(newProduct);
        return newProduct;
    }


}
