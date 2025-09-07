
/*
 * File: PerformanceLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: Performance / latency / resource usage logs.
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * PerformanceLogger
 * Emit metrics like response time, memory usage, CPU % for endpoints and tasks.
 */
@Component
public class PerformanceLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.performance");

    public void record(String msg) {
        logger.info("[PERF] " + msg);
    }
}
