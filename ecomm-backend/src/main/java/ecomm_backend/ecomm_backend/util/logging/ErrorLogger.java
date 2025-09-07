/*
 * File: ErrorLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: Dedicated error / exception logger (short stack traces).
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * ErrorLogger
 * Use for application exceptions and errors. This logger is designed to be an easy target
 * for routing into a dedicated error file.
 */
@Component
public class ErrorLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.error");

    /** Log a simple error message */
    public void error(String msg) {
        logger.error("[ERROR] " + msg);
    }

    /** Log an error with an exception/stacktrace */
    public void error(String msg, Throwable t) {
        logger.error("[ERROR] " + msg, t);
    }

    /** Log a warning */
    public void warn(String msg) {
        logger.warn("[ERROR] " + msg);
    }
}
