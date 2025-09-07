/**
 * ================================================================
 * File: SpecHeaderService.java
 * Location: ecomm_backend.ecomm_backend.service.product.category
 * Author: Viral Prajapati
 * Date: 30-Aug-2025
 * Description: Service class providing CRUD operations for 
 *              product specification headers (e.g., "Processor", "Display").
 * ================================================================
 */

package ecomm_backend.ecomm_backend.service.product.category;

// ========================== Import Statements ==========================

import ecomm_backend.ecomm_backend.entity.product.SpecHeader; 
// Entity class for specification headers

import ecomm_backend.ecomm_backend.repository.product.SpecHeaderRepository; 
// Repository interface for database operations on SpecHeader

import org.springframework.stereotype.Service; 
// Marks this class as a Spring-managed Service component

import java.util.List; 
// Used for returning lists of specification headers

import java.util.Optional; 
// Wrapper to handle possible null results when searching by ID

// ========================== Class Declaration ==========================

/**
 * Service layer for handling CRUD operations on SpecHeader entity.
 * Provides methods to create, retrieve, update, and delete specification headers.
 */
@Service
public class SpecHeaderService {

    // Injecting SpecHeaderRepository for database access
    private final SpecHeaderRepository specHeaderRepository;

    // Constructor injection of repository
    public SpecHeaderService(SpecHeaderRepository specHeaderRepository) {
        this.specHeaderRepository = specHeaderRepository;
    }

    // -------------------------- Create --------------------------

    /**
     * Creates a new specification header.
     * @param header SpecHeader object to be saved.
     * @return Saved SpecHeader entity.
     */
    public SpecHeader createSpecHeader(SpecHeader header) {
        return specHeaderRepository.save(header);
    }

    // -------------------------- Read --------------------------

    /**
     * Retrieves all specification headers from DB.
     * @return List of SpecHeader entities.
     */
    public List<SpecHeader> getAllSpecHeaders() {
        return specHeaderRepository.findAll();
    }

    /**
     * Retrieves a specification header by its ID.
     * @param id SpecHeader ID.
     * @return Optional containing SpecHeader if found.
     */
    public Optional<SpecHeader> getSpecHeaderById(Long id) {
        return specHeaderRepository.findById(id);
    }

    // -------------------------- Update --------------------------

    /**
     * Updates an existing specification header if it exists.
     * @param id SpecHeader ID.
     * @param updatedHeader Updated SpecHeader object.
     * @return Updated SpecHeader entity or null if not found.
     */
    public SpecHeader updateSpecHeader(Long id, SpecHeader updatedHeader) {
        return specHeaderRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedHeader.getName());
                    existing.setSortOrder(updatedHeader.getSortOrder());
                    return specHeaderRepository.save(existing);
                })
                .orElse(null);
    }

    // -------------------------- Delete --------------------------

    /**
     * Deletes a specification header by ID.
     * @param id SpecHeader ID.
     * @return true if deleted, false if not found.
     */
    public boolean deleteSpecHeader(Long id) {
        if (specHeaderRepository.existsById(id)) {
            specHeaderRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
