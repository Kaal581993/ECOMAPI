/*
 * File: AuditLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: Immutable audit trail entries (who did what and when).
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * AuditLogger
 * Designed for compliance/audit events. Route to an append-only store or file in production.
 */
@Component
public class AuditLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.audit");

    /**
     * Log an auditable action.
     * Format should be: [AUDIT] User=... action=... target=... details=...
     */
    public void audit(String msg) {
        logger.info("[AUDIT] " + msg);
    }
}
