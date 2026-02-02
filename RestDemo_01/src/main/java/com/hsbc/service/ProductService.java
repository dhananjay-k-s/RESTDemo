package com.hsbc.service;

import com.hsbc.entity.Product;
import com.hsbc.exception.InvalidIdException;
import com.hsbc.repo.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }
    public Product saveProduct(Product product){
        return productRepo.save(product);
    }
    public Product getProduct(int id) throws Exception {
        Optional<Product> optProduct = productRepo.findById(id);
        Product p1 = optProduct.orElseThrow(
                ()-> new InvalidIdException("Id is not valid " + id)
        );
        return p1;
    }
    public Product updateProduct(Product product) throws Exception {
        getProduct(product.getId());
        return productRepo.save(product);

    }

    public Product deleteProduct(int id) throws Exception {
        Product products = getProduct(id);
        productRepo.deleteById(id);
        return products;

    }
    public List<Product> findAllProduct(){
        return productRepo.findAll();

    }
    public Product findProductById(int id) throws Exception {
        Product product = getProduct(id);
        return product;
    }
    public List<Product> findProductByName(String name){
        List<Product> products = productRepo.findByName(name);
        return products;
    }

    public List<Product> findProductByPartialName(String name){
        List<Product> products = findProductByName(name);
        return products;
    }


}
