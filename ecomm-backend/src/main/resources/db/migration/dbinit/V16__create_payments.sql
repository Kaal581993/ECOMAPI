CREATE TABLE payments (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    invoice_id NUMBER NOT NULL,
    amount NUMBER(19,2) NOT NULL,
    payment_date DATE NOT NULL,
    method VARCHAR2(50) NOT NULL,
    status VARCHAR2(20) DEFAULT 'PENDING' NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR2(50),
    updated_by VARCHAR2(50),
    CONSTRAINT fk_payment_invoice FOREIGN KEY (invoice_id) REFERENCES invoices(id),
    CONSTRAINT uq_payment_unique_event UNIQUE (invoice_id, amount, payment_date, method),
    CONSTRAINT ck_payment_amount CHECK (amount > 0),
    CONSTRAINT ck_payment_status CHECK (status IN ('PENDING', 'SUCCESS', 'FAILED', 'REFUNDED'))
);

-- Indexes
CREATE INDEX idx_payment_invoice ON payments(invoice_id);
CREATE INDEX idx_payment_date ON payments(payment_date);
CREATE INDEX idx_payment_method ON payments(method);
CREATE INDEX idx_payment_amount ON payments(amount);
CREATE INDEX idx_payment_status ON payments(status);
CREATE INDEX idx_payment_created_by ON payments(created_by);
CREATE INDEX idx_payment_updated_by ON payments(updated_by);
CREATE INDEX idx_payment_created_at ON payments(created_at);                                
CREATE INDEX idx_payment_updated_at ON payments(updated_at);
