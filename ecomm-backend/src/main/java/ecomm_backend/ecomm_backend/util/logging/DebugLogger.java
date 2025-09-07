

/*
 * File: DebugLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: Very detailed debug logs for development/troubleshooting.
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * DebugLogger
 * Use sparingly in production unless debug-level logging is explicitly enabled.
 */
@Component
public class DebugLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.debug");

    public void debug(String msg) {
        logger.debug("[DEBUG] " + msg);
    }
}
