/*
 * ============================================================================
 * File Name   : Customer.java
 * Location    : src/main/java/ecomm_backend/ecomm_backend/entity/customer/Customer.java
 * Author      : Viral Prajapati
 * Created On  : 02-Sep-2025
 *
 * Description : Customer entity representing additional customer-specific details.
 *               Linked to User entity (1:1 relationship).
 * ============================================================================
 */

package ecomm_backend.ecomm_backend.entity.customer;

import ecomm_backend.ecomm_backend.entity.base.AuditableEntity;
import ecomm_backend.ecomm_backend.entity.user.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(
    name = "customers",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_customer_email", columnNames = {"email"})
    },
    indexes = {
        @Index(name = "idx_customer_user_id", columnList = "user_id"),
        @Index(name = "idx_customer_email", columnList = "email"),
        @Index(name = "idx_customer_last_name", columnList = "last_name"),
        @Index(name = "idx_customer_created_at", columnList = "created_at")
    }
)
@SequenceGenerator(name = "customers_seq", sequenceName = "customers_seq", allocationSize = 1)
public class Customer extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customers_seq")
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @NotBlank
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @NotBlank
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Email
    @Column(nullable = false, length = 150)
    private String email;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(length = 255)
    private String address;

    // ---- Getters & Setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
