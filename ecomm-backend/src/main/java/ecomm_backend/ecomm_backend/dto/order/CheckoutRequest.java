/**
 * File: CheckoutRequest.java
 * Package: ecomm_backend.ecomm_backend.dto.order
 * Author: Viral Prajapati
 * Date: 2025-08-29
 *
 * Purpose:
 *  - DTO used when client calls /checkout to convert cart to order.
 *  - Contains minimal payment & shipping info.
 */
package ecomm_backend.ecomm_backend.dto.order;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class CheckoutRequest implements Serializable {

    @NotNull(message = "cartId is required")
    private Long cartId;

    @NotBlank(message = "paymentMethod is required")
    private String paymentMethod; // e.g., "UPI", "CARD", "COD"

    @NotNull(message = "shippingAddress is required")
    private ShippingAddressDTO shippingAddress;

    private boolean saveAddress = false; // whether to save address to user profile

    public CheckoutRequest() {}

    public CheckoutRequest(Long cartId, String paymentMethod, ShippingAddressDTO shippingAddress, boolean saveAddress) {
        this.cartId = cartId;
        this.paymentMethod = paymentMethod;
        this.shippingAddress = shippingAddress;
        this.saveAddress = saveAddress;
    }

    // Getters / Setters
    public Long getCartId() { return cartId; }
    public void setCartId(Long cartId) { this.cartId = cartId; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public ShippingAddressDTO getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(ShippingAddressDTO shippingAddress) { this.shippingAddress = shippingAddress; }

    public boolean isSaveAddress() { return saveAddress; }
    public void setSaveAddress(boolean saveAddress) { this.saveAddress = saveAddress; }

    @Override
    public String toString() {
        return "CheckoutRequest{cartId=" + cartId + ", paymentMethod='" + paymentMethod + "', shippingAddress=" + shippingAddress + "}";
    }
}
