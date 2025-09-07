// /*
//  * ============================================================================
//  * File Name   : Cart.java
//  * Location    : src/main/java/ecomm_backend/ecomm_backend/entity/product/order/Cart.java
//  * Author      : Viral Prajapati
//  * Created On  : 03-Sep-2025
//  * Description : Entity class representing a shopping cart in the e-commerce
//  *               backend system. A Cart holds references to a user and 
//  *               the products they intend to purchase.
//  * ============================================================================
//  */

// package ecomm_backend.ecomm_backend.entity.product.order;
// // Defines the package location for this entity under product.order grouping.

// import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;

// /* ============================================================================
//  * Import Statements
//  * ============================================================================
//  */

// import jakarta.persistence.Entity; 
// // @Entity marks this class as a JPA entity, meaning it will be mapped to a database table.

// import jakarta.persistence.GeneratedValue; 
// // Used along with @Id to indicate that the primary key value is auto-generated.

// import jakarta.persistence.GenerationType; 
// // Specifies the strategy for generating primary key values (e.g., AUTO, IDENTITY).

// import jakarta.persistence.Id; 
// // Marks the field as the primary key of the entity.

// import jakarta.persistence.Table; 
// // @Table allows customization of the table name in the database.

// /* ============================================================================
//  * Class Declaration
//  * ============================================================================
//  */

// /**
//  * Cart entity class.
//  * Represents a user's shopping cart, where products are collected
//  * before proceeding to checkout and order placement.
//  * 
//  * This is a base stub version to ensure compile-safety and to allow 
//  * future expansion with relationships to User and Product entities.
//  */
// @Entity
// @Table(name = "carts") // Database table name will be "carts"
// public class Cart extends AuditableEntity {

//     /* ============================================================================
//      * Field Declarations
//      * ============================================================================
//      */

//     @Id // Marks this field as the primary key
//     @GeneratedValue(strategy = GenerationType.IDENTITY) 
//     // Auto-generates the ID value incrementally
//     private Long id;

//     // TODO: Future implementation will include:
//     // private User user;
//     // private List<CartItem> items;

//     /* ============================================================================
//      * Constructors
//      * ============================================================================
//      */

//     /**
//      * Default no-args constructor required by JPA.
//      */
//     public Cart() {
//         // No initialization logic required at this stage.
//     }

//     /**
//      * Parameterized constructor for convenience.
//      * Currently, only supports ID for stub purposes.
//      *
//      * @param id Primary key of the Cart
//      */
//     public Cart(Long id) {
//         this.id = id;
//     }

//     /* ============================================================================
//      * Getter and Setter Methods
//      * ============================================================================
//      */

//     /**
//      * Gets the ID of the Cart.
//      * 
//      * @return id of the cart
//      */
//     public Long getId() {
//         return id;
//     }

//     /**
//      * Sets the ID of the Cart.
//      * 
//      * @param id the primary key to assign
//      */
//     public void setId(Long id) {
//         this.id = id;
//     }

//     /* ============================================================================
//      * toString Method
//      * ============================================================================
//      */

//     /**
//      * Provides a string representation of the Cart entity.
//      * Useful for debugging and logging purposes.
//      *
//      * @return formatted string with cart details
//      */
//     @Override
//     public String toString() {
//         return "Cart{" +
//                 "id=" + id +
//                 '}';
//     }
// }



/*
 * ============================================================================
 * File Name   : Cart.java
 * Location    : src/main/java/ecomm_backend/ecomm_backend/entity/product/order/Cart.java
 * Author      : Viral Prajapati
 * Created On  : 03-Sep-2025
 * Description : Entity class representing a shopping cart in the e-commerce
 *               backend system. A Cart holds references to a user and 
 *               the products they intend to purchase.
 * ============================================================================
 */

package ecomm_backend.ecomm_backend.entity.product.order;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;

import jakarta.persistence.*;

/* ============================================================================
 * Class Declaration
 * ============================================================================
 */

@Entity
@Table(name = "carts")
@SequenceGenerator(name = "cart_seq", sequenceName = "cart_seq", allocationSize = 1)
public class Cart extends AuditableEntity {

    /* ============================================================================
     * Field Declarations
     * ============================================================================
     */

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cart_seq")
    private Long id;

    // TODO: Future implementation
    // private User user;
    // private List<CartItem> items;

    /* ============================================================================
     * Constructors
     * ============================================================================
     */

    public Cart() {
        // JPA default constructor
    }

    public Cart(Long id) {
        this.id = id;
    }

    /* ============================================================================
     * Getter and Setter Methods
     * ============================================================================
     */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /* ============================================================================
     * toString Method
     * ============================================================================
     */

    @Override
    public String toString() {
        return "Cart{" +
                "id=" + id +
                '}';
    }
}
