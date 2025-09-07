/*
 * File: AccessLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: Web server / API-level access logs (IP, method, route, response code).
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * AccessLogger
 * Records incoming HTTP requests; useful for traffic analytics and DDoS detection when combined
 * with an API gateway or ELK stack.
 */
@Component
public class AccessLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.access");

    /** Record access */
    public void access(String msg) {
        logger.info("[ACCESS] " + msg);
    }
}
