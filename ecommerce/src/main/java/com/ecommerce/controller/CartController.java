package com.ecommerce.controller;


import com.ecommerce.model.Cart;
import com.ecommerce.model.CartItem;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @PostMapping("/add")
    public Cart addToCart(@RequestParam Long userId,
                          @RequestParam Long productId,
                          @RequestParam Integer quantity){
        Cart cart = cartRepository.findByUserId(userId);

        if(cart==null){
            cart = new Cart();
            cart.setUserId(userId);
            cart = cartRepository.save(cart);
        }

        CartItem item = new CartItem();
        item.setProductId(productId);
        item.setQuantity(quantity);
        item.setCart(cart);

        cartItemRepository.save(item);

        return cart;
    }

    // View cart
    @GetMapping("/{userId}")
    public Cart viewCart(@PathVariable Long userId){
        return cartRepository.findByUserId(userId);
    }

    // Remove item
    @DeleteMapping("/remove/{itemId}")
    public void removeItem(@PathVariable Long itemId){
        cartItemRepository.deleteById(itemId);
    }
}
