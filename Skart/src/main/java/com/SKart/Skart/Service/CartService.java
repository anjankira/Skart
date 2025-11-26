package com.SKart.Skart.Service;

import com.SKart.Skart.Model.BulkAddToCartRequest;
import com.SKart.Skart.Entities.Cart;
import com.SKart.Skart.Entities.CartItem;
import com.SKart.Skart.Entities.Product;
import com.SKart.Skart.Repositories.CartItemRepository;
import com.SKart.Skart.Repositories.CartRepository;


import com.SKart.Skart.Repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    @Autowired
    public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public List<Cart> getAllCarts(){;
        return cartRepository.findAll();
    }

    public Cart getCartsByID(Integer id){
        return cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    public Cart addNewCart(@RequestBody Cart cart){
        return cartRepository.save(cart);
    }

    public Cart addItemToCart(Integer cartId, Integer productId, Integer quantity) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check stock
        if (quantity > product.getStock()) {
            throw new RuntimeException(
                    "OUT OF STOCK — Available stock: " + product.getStock()
            );
        }

        // Create CartItem
        CartItem item = new CartItem(product, quantity);
        item.setCart(cart);
        cart.getItems().add(item);

        return cartRepository.save(cart);
    }

    public Cart addBulkItemsToCart(BulkAddToCartRequest request) {

        Cart cart = cartRepository.findById(request.getCartId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        for (BulkAddToCartRequest.Item i : request.getItems()) {

            Product product = productRepository.findById(i.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (i.getQuantity() > product.getStock()) {
                throw new RuntimeException("OUT OF STOCK for product ID: " +
                        i.getProductId() + " — Available: " + product.getStock());
            }

            CartItem item = new CartItem(product, i.getQuantity());
            item.setCart(cart);
            cart.getItems().add(item);
        }

        return cartRepository.save(cart);
    }

    public Cart removeIteminCart(Integer cartId, Integer productId){
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem itemToRemove = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));

        cart.removeItem(itemToRemove);

        return cartRepository.save(cart);
    }

    public Cart clearCart(Integer cartId){
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.removeAllItems();

        return cartRepository.save(cart);
    }

    public void deleteCart(Integer id) {
        if (!cartRepository.existsById(id)) {
            throw new RuntimeException("Cart not found");
        }
        cartRepository.deleteById(id);
    }
}
