/*
 * File: SecurityLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: Authentication/authorization events (login attempts, role changes, permission violations).
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * SecurityLogger
 * Use to log auth events (successful/failed logins, role grants, permission changes).
 */
@Component
public class SecurityLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.security");

    /** Log informational security events (e.g., login success) */
    public void info(String msg) {
        logger.info("[SECURITY] " + msg);
    }

    /** Log failed attempts / warnings */
    public void warn(String msg) {
        logger.warn("[SECURITY] " + msg);
    }

    /** Log security errors (attack, violations) */
    public void error(String msg, Throwable t) {
        logger.error("[SECURITY] " + msg, t);
    }
}
