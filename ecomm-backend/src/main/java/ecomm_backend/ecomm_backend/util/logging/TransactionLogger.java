/*
 * File: TransactionLogger.java
 * Location: ecomm_backend/ecomm_backend/logging
 * Purpose: Business transaction logs (orders, payments, refunds).
 */

package ecomm_backend.ecomm_backend.util.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * TransactionLogger
 * End-to-end transaction records (OrderID, PaymentID, status, amounts).
 */
@Component
public class TransactionLogger {

    private static final Logger logger = LoggerFactory.getLogger("ecomm_backend.transaction");

    public void info(String msg) {
        logger.info("[TRANSACTION] " + msg);
    }

    public void error(String msg, Throwable t) {
        logger.error("[TRANSACTION] " + msg, t);
    }
}
