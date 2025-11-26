package com.SKart.Skart.Controllers;

import com.SKart.Skart.Model.BulkAddToCartRequest;
import com.SKart.Skart.Entities.Cart;

import com.SKart.Skart.Service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartControllers {

    private final CartService cartService;

    public CartControllers(CartService cartService) {
        this.cartService = cartService;
    }


    @GetMapping("/all")
    public List<Cart> getAllCarts(){
        return cartService.getAllCarts();
    }

    @GetMapping("/all/{id}")
    public Cart getCartsByID(@RequestParam Integer id){
        return cartService.getCartsByID(id);
    }

    @PostMapping("/add")
    public Cart addNewCart(@RequestBody Cart cart){
        return cartService.addNewCart(cart);
    }

    @PostMapping("/items/add/{id}")
    public Cart addItemToCart(@PathVariable Integer id, @RequestParam Integer productID, @RequestParam Integer quantity){
        return cartService.addItemToCart(id,productID,quantity);
    }

    @PostMapping("/items/add/bulk")
    public  Cart addBulkItemsToCart(@RequestBody BulkAddToCartRequest request){
        return cartService.addBulkItemsToCart(request);
    }

    @DeleteMapping("/items/remove/{id}")
    public Cart removeIteminCart(@PathVariable Integer id, @RequestParam Integer productID){
        return cartService.removeIteminCart(id,productID);
    }

    @DeleteMapping("/items/clear/{id}")
    public Cart clearCart(@PathVariable Integer id){
        return cartService.clearCart(id);
    }

    @DeleteMapping("/remove")
    public String deleteCart(@PathVariable Integer id){
        cartService.deleteCart(id);
        return "Cart deleted Successfully";
    }

}
