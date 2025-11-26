package com.SKart.Skart.Service;


import com.SKart.Skart.Entities.Product;
import com.SKart.Skart.Repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> addProductsBulk(List<Product> products) {
        return productRepository.saveAll(products);
    }

    public Product updateProduct(Integer id, Product newData) {
        Product existing = getProductById(id);

        existing.setName(newData.getName());
        existing.setPrice(newData.getPrice());
        existing.setStock(newData.getStock());

        return productRepository.save(existing);
    }

    public Product updateStock(Integer id, Integer quantity) {
        Product product = getProductById(id);
        product.setStock(quantity);
        return productRepository.save(product);
    }

    public void deleteProduct(Integer id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }
        productRepository.deleteById(id);
    }
}
