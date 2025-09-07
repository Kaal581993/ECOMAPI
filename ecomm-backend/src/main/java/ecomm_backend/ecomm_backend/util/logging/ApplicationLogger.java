/**
 * ================================================================
 * File: ApplicationLogger.java
 * Location: ecomm_backend/ecomm_backend/logging/
 * Author: Viral Prajapati
 * Date: 02-Sep-2025
 * Description: Utility class for handling general application logs.
 * ================================================================
 */

package ecomm_backend.ecomm_backend.util.logging;

// Importing SLF4J Logger and LoggerFactory for logging purposes
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
// Importing Spring's Component annotation to register this class as a Spring Bean
import org.springframework.stereotype.Component;
/**
 * ApplicationLogger
 * Centralized helper to produce application-level logs.
 * Uses logger name "ecomm_backend.application" so log routing can separate files per category.
 */
@Component
public class ApplicationLogger {

    // Category-specific logger (use a distinct name to route logs)
    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.application");

    /** Info-level app events */
    public void info(String msg) {
        logger.info("[APPLICATION] " + msg);
    }

    /** Warn-level app events */
    public void warn(String msg) {
        logger.warn("[APPLICATION] " + msg);
    }

    /** Error-level app events */
    public void error(String msg) {
        logger.error("[APPLICATION] " + msg);
    }

    /** Debug-level app events */
    public void debug(String msg) {
        logger.debug("[APPLICATION] " + msg);
    }
}
