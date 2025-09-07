/*
 * File: SystemLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: System / middleware level logging helpers (memory, OS events).
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * SystemLogger
 * Emits logs related to system-level events that the application records.
 */
@Component
public class SystemLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.system");

    public void info(String msg) {
        logger.info("[SYSTEM] " + msg);
    }

    public void warn(String msg) {
        logger.warn("[SYSTEM] " + msg);
    }

    public void error(String msg, Throwable t) {
        logger.error("[SYSTEM] " + msg, t);
    }

    public void debug(String msg) {
        logger.debug("[SYSTEM] " + msg);
    }
}