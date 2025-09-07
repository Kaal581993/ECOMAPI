

/*
 * File: CrashLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: Fatal/crash logs and dumps.
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * CrashLogger
 * Intended to be used for fatal exceptions and signals (post-mortem analysis).
 */
@Component
public class CrashLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.crash");

    public void fatal(String msg, Throwable t) {
        // Log as error with [CRASH] -- route this logger to a crash-specific sink if desired.
        logger.error("[CRASH] " + msg, t);
    }
}
