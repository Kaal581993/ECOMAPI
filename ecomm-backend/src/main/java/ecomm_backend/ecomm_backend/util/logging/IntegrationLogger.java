
/*
 * File: IntegrationLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: External API / integration logs (outbound/inbound to third parties).
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * IntegrationLogger
 * Logs requests/responses toward external services (payment gateway, shipping provider, etc.).
 */
@Component
public class IntegrationLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.integration");

    public void outbound(String msg) {
        logger.info("[OUTBOUND] " + msg);
    }

    public void inbound(String msg) {
        logger.info("[INBOUND] " + msg);
    }

    public void error(String msg, Throwable t) {
        logger.error("[INTEGRATION] " + msg, t);
    }
}
