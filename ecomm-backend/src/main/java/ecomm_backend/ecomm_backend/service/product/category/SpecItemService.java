/**
 * ================================================================
 * File: SpecItemService.java
 * Location: ecomm_backend.ecomm_backend.service.product.category
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description: Service class providing CRUD operations for 
 *              specification items under a specification header 
 *              (e.g., "Intel i7", "AMOLED 120Hz").
 * ================================================================
 */

package ecomm_backend.ecomm_backend.service.product.category;

// ========================== Import Statements ==========================

import ecomm_backend.ecomm_backend.entity.product.SpecItem; 
// Entity class for specification items

import ecomm_backend.ecomm_backend.repository.product.SpecItemRepository; 
// Repository interface for database operations on SpecItem

import org.springframework.stereotype.Service; 
// Marks this class as a Spring-managed Service component

import java.util.List; 
// Used for returning lists of specification items

import java.util.Optional; 
// Wrapper to handle possible null results when searching by ID

// ========================== Class Declaration ==========================

/**
 * Service layer for handling CRUD operations on SpecItem entity.
 * Provides methods to create, retrieve, update, and delete specification items.
 */
@Service
public class SpecItemService {

    // Injecting SpecItemRepository for database access
    private final SpecItemRepository specItemRepository;

    // Constructor injection of repository
    public SpecItemService(SpecItemRepository specItemRepository) {
        this.specItemRepository = specItemRepository;
    }

    // -------------------------- Create --------------------------

    /**
     * Creates a new specification item.
     * @param item SpecItem object to be saved.
     * @return Saved SpecItem entity.
     */
    public SpecItem createSpecItem(SpecItem item) {
        return specItemRepository.save(item);
    }

    // -------------------------- Read --------------------------

    /**
     * Retrieves all specification items from DB.
     * @return List of SpecItem entities.
     */
    public List<SpecItem> getAllSpecItems() {
        return specItemRepository.findAll();
    }

    /**
     * Retrieves a specification item by its ID.
     * @param id SpecItem ID.
     * @return Optional containing SpecItem if found.
     */
    public Optional<SpecItem> getSpecItemById(Long id) {
        return specItemRepository.findById(id);
    }

    // -------------------------- Update --------------------------

    /**
     * Updates an existing specification item if it exists.
     * @param id SpecItem ID.
     * @param updatedItem Updated SpecItem object.
     * @return Updated SpecItem entity or null if not found.
     */
    public SpecItem updateSpecItem(Long id, SpecItem updatedItem) {
        return specItemRepository.findById(id)
                .map(existing -> {
                    existing.setSpecKey(updatedItem.getSpecKey());
                    existing.setSpecValue(updatedItem.getSpecValue());
                    existing.setSortOrder(updatedItem.getSortOrder());
                    return specItemRepository.save(existing);
                })
                .orElse(null);
    }

    // -------------------------- Delete --------------------------

    /**
     * Deletes a specification item by ID.
     * @param id SpecItem ID.
     * @return true if deleted, false if not found.
     */
    public boolean deleteSpecItem(Long id) {
        if (specItemRepository.existsById(id)) {
            specItemRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
