package ecomm_backend.ecomm_backend.util;

import java.io.Serializable;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;
import org.springframework.stereotype.Component;

/**
 * Database-agnostic ID generator that works with both Oracle sequences and H2 auto-increment
 * For Oracle: uses sequences
 * For H2: uses auto-increment/identity
 */
@Component
public class DatabaseAgnosticIdGenerator implements IdentifierGenerator {

    @Override
    public Serializable generate(SharedSessionContractImplementor session, Object object) {
        // For H2 and other databases that support identity, let the database handle it
        // For Oracle, this would be handled by the @SequenceGenerator
        return null; // Let Hibernate handle it based on the @GeneratedValue strategy
    }
}