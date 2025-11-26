package com.SKart.Skart.Controllers;

import com.SKart.Skart.Entities.Product;

import com.SKart.Skart.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/list")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {
        return productService.getProductById(id);
    }

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @PostMapping("/add/bulk")
    public List<Product> addProductsBulk(@RequestBody List<Product> products) {
        return productService.addProductsBulk(products);
    }

    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable Integer id,
                                 @RequestBody Product newData) {
        return productService.updateProduct(id, newData);
    }

    @PutMapping("/{id}/quantity")
    public Product updateStock(@PathVariable Integer id,
                               @RequestParam Integer quantity) {
        return productService.updateStock(id, quantity);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}

