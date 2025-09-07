// /*
//  * File: Order.java
//  * Location: ecomm_backend/ecomm_backend/entity/product/order
//  * Author: Viral Prajapati
//  * Date: 02-Sep-2025
//  *
//  * Description:
//  * Base entity stub for Order.
//  * This class currently contains only an ID field.
//  * It will be expanded later with order details, user relation, cart relation, etc.
//  */

// package ecomm_backend.ecomm_backend.entity.product.order;

// import jakarta.persistence.Entity; // Marks class as a JPA entity
// import jakarta.persistence.GeneratedValue; // For auto-generating primary keys
// import jakarta.persistence.GenerationType; // Defines key generation strategy
// import jakarta.persistence.Id; // Marks primary key field
// import jakarta.persistence.SequenceGenerator;
// import jakarta.persistence.Table; // Maps entity to DB table
// import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
// import jakarta.persistence.Column; // Maps field to DB column
// import jakarta.persistence.EnumType; // For enum mapping
// import jakarta.persistence.Enumerated; // For enum mapping

// @Entity
// @Table(name = "orders") // Using plural form to avoid SQL reserved keyword conflict
// @SequenceGenerator(name = "orders_seq", sequenceName = "orders_seq", allocationSize = 1)
// public class Order extends AuditableEntity {

//     @Id
//         @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "orders_seq")
//     // Alternative strategy if sequence is not preferred:
//     //@GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id; // Primary key for Order

//     @Column(name = "customer_id")
//     private Long customerId;

//     @Enumerated(EnumType.STRING)
//     @Column(name = "status")
//     private OrderStatus status;

//     // ---- Getters and Setters ----
//     public Long getId() {
//         return id;
//     }

//     public void setId(Long id) {
//         this.id = id;
//     }

//     public Long getCustomerId() {
//         return customerId;
//     }

//     public void setCustomerId(Long customerId) {
//         this.customerId = customerId;
//     }

//     public OrderStatus getStatus() {
//         return status;
//     }

//     public void setStatus(OrderStatus status) {
//         this.status = status;
//     }
// }


/*
 * ============================================================================
 * File Name   : Order.java
 * Location    : src/main/java/ecomm_backend/ecomm_backend/entity/product/order/Order.java
 * Author      : Viral Prajapati
 * Created On  : 02-Sep-2025
 * Description : Entity class representing a customer order in the e-commerce
 *               backend system. Tracks which customer placed the order, its
 *               current status, and audit metadata.
 * ============================================================================
 */

package ecomm_backend.ecomm_backend.entity.product.order;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "orders") // Plural to avoid SQL reserved keyword conflict
@SequenceGenerator(name = "orders_seq", sequenceName = "orders_seq", allocationSize = 1)
public class Order extends AuditableEntity {

    /* ============================================================================
     * Field Declarations
     * ============================================================================
     */

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "orders_seq")
    private Long id; // Primary key for Order

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private OrderStatus status;

    /* ============================================================================
     * Getters and Setters
     * ============================================================================
     */

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    /* ============================================================================
     * toString Method
     * ============================================================================
     */
    @Override
    public String toString() {
        return "Order{" +
               "id=" + id +
               ", customerId=" + customerId +
               ", status=" + status +
               '}';
    }
}
