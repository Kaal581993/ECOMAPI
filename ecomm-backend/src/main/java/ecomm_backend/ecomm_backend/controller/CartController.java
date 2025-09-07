/**
 * File: CartController.java
 * Package: ecomm_backend.ecomm_backend.controller
 * Author: Kilo Code Assistant
 * Date: 2025-09-02
 *
 * Purpose:
 *  - REST Controller for managing shopping carts
 *  - Handles CRUD operations for user carts and cart items
 *  - Integrates with CartDTO and CartItemDTO for data transfer
 */
package ecomm_backend.ecomm_backend.controller;

import ecomm_backend.ecomm_backend.dto.order.CartDTO;
import ecomm_backend.ecomm_backend.dto.order.CartItemDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    // In a real implementation, these would be injected services
    // For now, we'll use an in-memory map to simulate cart storage
    private static final Map<Long, CartDTO> carts = new HashMap<>();
    
    /**
     * Get a user's cart by ID
     *
     * @param cartId ID of the cart to retrieve
     * @return ResponseEntity containing the CartDTO
     */
    @GetMapping("/{id}")
    public ResponseEntity<CartDTO> getCart(@PathVariable("id") Long cartId) {
        CartDTO cart = carts.get(cartId);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cart);
    }
    
    /**
     * Create a new cart for a user
     *
     * @param userId ID of the user to create a cart for
     * @return ResponseEntity containing the created CartDTO
     */
    @PostMapping
    public ResponseEntity<CartDTO> createCart(@RequestParam Long userId) {
        // In a real implementation, we would validate the user exists
        CartDTO cart = new CartDTO();
        cart.setUserId(userId);
        
        // Generate a simple ID (in reality, this would come from a database)
        long cartId = carts.size() + 1;
        cart.setId(cartId);
        
        carts.put(cartId, cart);
        return new ResponseEntity<>(cart, HttpStatus.CREATED);
    }
    
    /**
     * Add an item to a cart
     *
     * @param cartId ID of the cart to add the item to
     * @param item CartItemDTO representing the item to add
     * @return ResponseEntity containing the updated CartDTO
     */
    @PostMapping("/{id}/items")
    public ResponseEntity<CartDTO> addItemToCart(
            @PathVariable("id") Long cartId,
            @RequestBody CartItemDTO item) {
        
        CartDTO cart = carts.get(cartId);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        
        // Add the item to the cart
        cart.addItem(item);
        
        // In a real implementation, we would save to a database
        carts.put(cartId, cart);
        
        return ResponseEntity.ok(cart);
    }
    
    /**
     * Update an item in a cart
     *
     * @param cartId ID of the cart containing the item
     * @param itemId ID of the item to update
     * @param item CartItemDTO with updated values
     * @return ResponseEntity containing the updated CartDTO
     */
    @PutMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<CartDTO> updateCartItem(
            @PathVariable Long cartId,
            @PathVariable Long itemId,
            @RequestBody CartItemDTO item) {
        
        CartDTO cart = carts.get(cartId);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        
        // Find and update the item
        // In a real implementation, we would have a more robust way to find items
        cart.getItems().stream()
            .filter(i -> i.getId().equals(itemId))
            .findFirst()
            .ifPresentOrElse(
                existingItem -> {
                    existingItem.setQuantity(item.getQuantity());
                    existingItem.setUnitPrice(item.getUnitPrice());
                    existingItem.recalculateTotal();
                },
                () -> {
                    // If item not found, add it
                    item.setId(itemId);
                    cart.addItem(item);
                }
            );
        
        // Recalculate cart total
        cart.recalculateTotal();
        
        // In a real implementation, we would save to a database
        carts.put(cartId, cart);
        
        return ResponseEntity.ok(cart);
    }
    
    /**
     * Remove an item from a cart
     *
     * @param cartId ID of the cart containing the item
     * @param itemId ID of the item to remove
     * @return ResponseEntity with HTTP 204 No Content if successful
     */
    @DeleteMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<Void> removeItemFromCart(
            @PathVariable Long cartId,
            @PathVariable Long itemId) {
        
        CartDTO cart = carts.get(cartId);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        
        // Remove the item
        cart.getItems().removeIf(item -> item.getId().equals(itemId));
        
        // Recalculate cart total
        cart.recalculateTotal();
        
        // In a real implementation, we would save to a database
        carts.put(cartId, cart);
        
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Clear all items from a cart
     *
     * @param cartId ID of the cart to clear
     * @return ResponseEntity with HTTP 204 No Content if successful
     */
    @DeleteMapping("/{id}/items")
    public ResponseEntity<Void> clearCart(@PathVariable("id") Long cartId) {
        CartDTO cart = carts.get(cartId);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        
        // Clear all items
        cart.getItems().clear();
        cart.recalculateTotal();
        
        // In a real implementation, we would save to a database
        carts.put(cartId, cart);
        
        return ResponseEntity.noContent().build();
    }
}
