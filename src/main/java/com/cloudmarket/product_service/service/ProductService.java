package com.cloudmarket.product_service.service;

import com.cloudmarket.product_service.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    private Long nextId = 4L;

    public ProductService() {

        products.add(new Product(1l, "Laptop", 2500000, 10));
        products.add(new Product(2l, "Mouse", 50000, 25));
        products.add(new Product(3l, "Teclado", 150000, 15));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Optional<Product> getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public Product  createProduct(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    public Optional<Product> updateProduct(Long id, Product UpdateProduct) {

        Optional<Product> existingProduct = getProductById(id);

        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setName(UpdateProduct.getName());
            product.setPrice(UpdateProduct.getPrice());
            product.setStock(UpdateProduct.getStock());
            return Optional.of(product);
        }

        return Optional.empty();
    }

    public boolean deleteProduct(Long id) {
        return products.removeIf(p -> p.getId().equals(id));
    }
}
