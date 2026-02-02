package com.hsbc.controller;

import com.hsbc.entity.Product;
import com.hsbc.exception.InvalidIdException;
import com.hsbc.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/products")
public class ProductController {
    ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping
    public List<Product> findAllProducts(){
        List<Product> products = productService.findAllProduct();
        return products;
    }
    @PostMapping
    public Product saveProduct(@RequestBody Product product){
        return productService.saveProduct(product);

    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> findProductById(@PathVariable int id) throws Exception {
        Product product = productService.findProductById(id);
        return ResponseEntity.ok(product);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Product> deleteProduct(@PathVariable int id) throws Exception {
        Product products = productService.deleteProduct(id);
        return ResponseEntity.ok(products);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product product) throws Exception {
        Product updated = productService.updateProduct(product);
        return ResponseEntity.ok(product);
    }


}
//findall
//findbyid
//save
//update
//delete