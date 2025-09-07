
/*
 * File: DatabaseLogger.java
 * Location: src/main/java/util/logging/
 * Author: Viral Prajapati
 * Date: 2025-09-04
 *
 * Description:
 * Utility class for logging database-related errors into a dedicated log file.
 * Uses SLF4J with Logback as the underlying implementation.
 * 
 * Logs will be appended with timestamps to `logs/db-errors.log`.
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * DatabaseLogger is a utility class for capturing and persisting
 * all DB-related errors (connection failures, Flyway issues, SQL errors).
 */
public class DatabaseLogger {

    // Create a dedicated logger named "DB_LOGGER"
    private static final Logger logger = LoggerFactory.getLogger("DB_LOGGER");

    /**
     * Logs a database error with message only.
     * @param message The error message to be logged.
     */
    public static void logError(String message) {
        logger.error(message);
    }

    /**
     * Logs a database error with message and exception details.
     * @param message The error message to be logged.
     * @param exception The exception to include in the log.
     */
    public static void logError(String message, Throwable exception) {
        logger.error(message, exception);
    }

    /**
     * Logs an informational message related to DB operations.
     * @param message The informational message.
     */
    public static void logInfo(String message) {
        logger.info(message);
    }

    /**
     * Logs a warning related to DB operations.
     * @param message The warning message.
     */
    public static void logWarn(String message) {
        logger.warn(message);
    }
}
