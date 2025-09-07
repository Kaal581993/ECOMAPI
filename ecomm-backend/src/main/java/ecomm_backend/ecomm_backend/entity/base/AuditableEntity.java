/**
 * ================================================================
 * File: AuditableEntity.java
 * Location: ecomm_backend/ecomm_backend/entity/base/AuditableEntity.java
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 *
 * Description:
 * ----------------------------------------------------------------
 * This abstract base entity provides auditing fields for all entities
 * within the Ecomm application. It ensures consistent tracking of 
 * creation and modification details across the database.
 *
 * Features:
 * - createdBy (User who created the entity)
 * - createdAt (Timestamp when entity was created)
 * - modifiedBy (User who last modified the entity)
 * - modifiedAt (Timestamp of last modification)
 *
 * All entities extending this class will inherit these fields.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.entity.base; 
// Package for base entity classes used across the project

// =========================== Import Statements ===========================
import jakarta.persistence.Column;  
// @Column annotation allows us to define DB column details (nullable, name, etc.)
import jakarta.persistence.MappedSuperclass;  
// @MappedSuperclass is used so child entities inherit fields, 
// but this class itself does not map to a table.
import java.time.LocalDateTime;  
// LocalDateTime is used to store timestamps for auditing

// =========================== Class Declaration ===========================
@MappedSuperclass  
// Ensures fields are inherited by child entity classes but no table is created for this class
public abstract class AuditableEntity {

    // ======================== Field Declarations ========================

    @Column(name = "created_by", updatable = false, nullable = false)
    // 'created_by' - Stores the identifier (username/id) of the user who created the record
    private String createdBy;

    @Column(name = "created_at", updatable = false, nullable = false)
    // 'created_at' - Stores the timestamp when the record was first created
    private LocalDateTime createdAt;

    @Column(name = "modified_by")
    // 'modified_by' - Stores the identifier of the user who last modified the record
    private String modifiedBy;

    @Column(name = "modified_at")
    // 'modified_at' - Stores the timestamp of the last modification
    private LocalDateTime modifiedAt;

    // ======================== Getters and Setters ========================

    /**
     * Gets the user who created the entity.
     * @return createdBy - The identifier of the creator.
     */
    public String getCreatedBy() {
        return createdBy;
    }

    /**
     * Sets the user who created the entity.
     * @param createdBy - Identifier of the creator.
     */
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    /**
     * Gets the timestamp of entity creation.
     * @return createdAt - LocalDateTime of creation.
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Sets the timestamp of entity creation.
     * @param createdAt - LocalDateTime of creation.
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Gets the user who last modified the entity.
     * @return modifiedBy - The identifier of the last modifier.
     */
    public String getModifiedBy() {
        return modifiedBy;
    }

    /**
     * Sets the user who last modified the entity.
     * @param modifiedBy - Identifier of the last modifier.
     */
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    /**
     * Gets the timestamp of the last modification.
     * @return modifiedAt - LocalDateTime of last modification.
     */
    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }

    /**
     * Sets the timestamp of the last modification.
     * @param modifiedAt - LocalDateTime of last modification.
     */
    public void setModifiedAt(LocalDateTime modifiedAt) {
        this.modifiedAt = modifiedAt;
    }
}
