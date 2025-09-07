CREATE SEQUENCE invoices_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE invoices (
    id NUMBER PRIMARY KEY DEFAULT invoices_seq.NEXTVAL,
    invoice_number VARCHAR2(255) NOT NULL UNIQUE,
    invoice_date DATE NOT NULL,
    total_amount NUMBER(19,2) NOT NULL,
    status VARCHAR2(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR2(255),
    updated_by VARCHAR2(255)
);

-- Indexes
CREATE INDEX idx_invoices_date ON invoices(invoice_date);
CREATE INDEX idx_invoices_status ON invoices(status);
