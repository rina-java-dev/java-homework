CREATE TABLE pay
(
  cardBr VARCHAR2(16) PRIMARY KEY,
  salary NUMBER(12,2) NOT NULL CHECK (salary >= 0),
  commission_pct NUMBER(5,4) NULL CHECK (commission_pct >= 0),
  employee_id NUMBER NOT NULL,
  CONSTRAINT fk_pay_employee
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
    ON DELETE CASCADE
);