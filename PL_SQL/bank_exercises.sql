-- Bank PL/SQL Exercises
-- Schema creation and sample data

SET SERVEROUTPUT ON;

-- Table definitions
CREATE TABLE Customers (
    CustomerID NUMBER PRIMARY KEY,
    Name VARCHAR2(100),
    DOB DATE,
    Balance NUMBER,
    LastModified DATE
);

CREATE TABLE Accounts (
    AccountID NUMBER PRIMARY KEY,
    CustomerID NUMBER,
    AccountType VARCHAR2(20),
    Balance NUMBER,
    LastModified DATE,
    CONSTRAINT fk_accounts_customers FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID)
);

CREATE TABLE Transactions (
    TransactionID NUMBER PRIMARY KEY,
    AccountID NUMBER,
    TransactionDate DATE,
    Amount NUMBER,
    TransactionType VARCHAR2(10),
    CONSTRAINT fk_transactions_accounts FOREIGN KEY (AccountID) REFERENCES Accounts(AccountID)
);

CREATE TABLE Loans (
    LoanID NUMBER PRIMARY KEY,
    CustomerID NUMBER,
    LoanAmount NUMBER,
    InterestRate NUMBER,
    StartDate DATE,
    EndDate DATE,
    CONSTRAINT fk_loans_customers FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID)
);

CREATE TABLE Employees (
    EmployeeID NUMBER PRIMARY KEY,
    Name VARCHAR2(100),
    Position VARCHAR2(50),
    Salary NUMBER,
    Department VARCHAR2(50),
    HireDate DATE
);

-- Sample data
INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified)
VALUES (1, 'John Doe', TO_DATE('1985-05-15', 'YYYY-MM-DD'), 1000, SYSDATE);
INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified)
VALUES (2, 'Jane Smith', TO_DATE('1990-07-20', 'YYYY-MM-DD'), 1500, SYSDATE);
INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified)
VALUES (3, 'Mary Johnson', TO_DATE('1958-01-05', 'YYYY-MM-DD'), 12000, SYSDATE);
INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified)
VALUES (4, 'Peter Parker', TO_DATE('1970-10-12', 'YYYY-MM-DD'), 500, SYSDATE);

INSERT INTO Accounts (AccountID, CustomerID, AccountType, Balance, LastModified)
VALUES (1, 1, 'Savings', 1000, SYSDATE);
INSERT INTO Accounts (AccountID, CustomerID, AccountType, Balance, LastModified)
VALUES (2, 2, 'Checking', 1500, SYSDATE);
INSERT INTO Accounts (AccountID, CustomerID, AccountType, Balance, LastModified)
VALUES (3, 3, 'Savings', 12000, SYSDATE);
INSERT INTO Accounts (AccountID, CustomerID, AccountType, Balance, LastModified)
VALUES (4, 4, 'Checking', 500, SYSDATE);

INSERT INTO Transactions (TransactionID, AccountID, TransactionDate, Amount, TransactionType)
VALUES (1, 1, SYSDATE, 200, 'Deposit');
INSERT INTO Transactions (TransactionID, AccountID, TransactionDate, Amount, TransactionType)
VALUES (2, 2, SYSDATE, 300, 'Withdrawal');
INSERT INTO Transactions (TransactionID, AccountID, TransactionDate, Amount, TransactionType)
VALUES (3, 3, SYSDATE - 10, 1500, 'Deposit');
INSERT INTO Transactions (TransactionID, AccountID, TransactionDate, Amount, TransactionType)
VALUES (4, 4, SYSDATE - 5, 200, 'Withdrawal');

INSERT INTO Loans (LoanID, CustomerID, LoanAmount, InterestRate, StartDate, EndDate)
VALUES (1, 1, 5000, 5, SYSDATE - 365, ADD_MONTHS(SYSDATE, 60));
INSERT INTO Loans (LoanID, CustomerID, LoanAmount, InterestRate, StartDate, EndDate)
VALUES (2, 3, 10000, 4.5, SYSDATE - 200, ADD_MONTHS(SYSDATE, 48));

INSERT INTO Employees (EmployeeID, Name, Position, Salary, Department, HireDate)
VALUES (1, 'Alice Johnson', 'Manager', 70000, 'HR', TO_DATE('2015-06-15', 'YYYY-MM-DD'));
INSERT INTO Employees (EmployeeID, Name, Position, Salary, Department, HireDate)
VALUES (2, 'Bob Brown', 'Developer', 60000, 'IT', TO_DATE('2017-03-20', 'YYYY-MM-DD'));
INSERT INTO Employees (EmployeeID, Name, Position, Salary, Department, HireDate)
VALUES (3, 'Chloe Williams', 'Analyst', 55000, 'Finance', TO_DATE('2018-01-10', 'YYYY-MM-DD'));

COMMIT;

-- Exercise 1: Control Structures
-- Scenario 1: Discount interest rates for customers above 60.
DECLARE
    v_customer_id Customers.CustomerID%TYPE;
    v_age NUMBER;
    v_new_rate NUMBER;
BEGIN
    FOR loan_rec IN (SELECT l.LoanID, l.CustomerID, l.InterestRate, c.DOB
                     FROM Loans l
                     JOIN Customers c ON l.CustomerID = c.CustomerID) LOOP
        v_age := TRUNC(MONTHS_BETWEEN(SYSDATE, loan_rec.DOB) / 12);
        IF v_age > 60 THEN
            v_new_rate := loan_rec.InterestRate * 0.9;
            UPDATE Loans
            SET InterestRate = v_new_rate
            WHERE LoanID = loan_rec.LoanID;
        END IF;
    END LOOP;
    DBMS_OUTPUT.PUT_LINE('Interest rates updated for senior customers.');
END;
/

-- Scenario 2: Promote customers to VIP based on balance.
ALTER TABLE Customers ADD (Status VARCHAR2(20));
UPDATE Customers SET Status = 'Regular';

DECLARE
    v_balance_threshold NUMBER := 10000;
BEGIN
    FOR cust IN (SELECT CustomerID, Balance FROM Customers) LOOP
        IF cust.Balance >= v_balance_threshold THEN
            UPDATE Customers
            SET Status = 'VIP'
            WHERE CustomerID = cust.CustomerID;
        END IF;
    END LOOP;
    DBMS_OUTPUT.PUT_LINE('VIP status assigned based on balance.');
END;
/

-- Scenario 3: Remind customers whose loans are due in next 30 days.
DECLARE
    v_count NUMBER := 0;
BEGIN
    FOR due_rec IN (SELECT c.CustomerID, c.Name, l.LoanID, l.EndDate
                    FROM Loans l
                    JOIN Customers c ON l.CustomerID = c.CustomerID
                    WHERE l.EndDate <= SYSDATE + 30
                      AND l.EndDate >= SYSDATE) LOOP
        DBMS_OUTPUT.PUT_LINE('Reminder: Customer ' || due_rec.Name || ' (ID=' || due_rec.CustomerID || 
                             ') has loan ' || due_rec.LoanID || ' due on ' || TO_CHAR(due_rec.EndDate, 'YYYY-MM-DD')); 
        v_count := v_count + 1;
    END LOOP;
    DBMS_OUTPUT.PUT_LINE(v_count || ' reminders generated for loans due within 30 days.');
END;
/

-- Exercise 2: Error Handling
-- Scenario 1: Handle exceptions during fund transfer.
DECLARE
    v_from_account NUMBER := 1;
    v_to_account NUMBER := 2;
    v_amount NUMBER := 250;
BEGIN
    BEGIN
        UPDATE Accounts SET Balance = Balance - v_amount WHERE AccountID = v_from_account;
        IF SQL%ROWCOUNT = 0 THEN
            RAISE_APPLICATION_ERROR(-20001, 'Source account not found.');
        END IF;
        IF (SELECT Balance FROM Accounts WHERE AccountID = v_from_account) < 0 THEN
            RAISE_APPLICATION_ERROR(-20002, 'Insufficient funds in source account.');
        END IF;
        UPDATE Accounts SET Balance = Balance + v_amount WHERE AccountID = v_to_account;
        IF SQL%ROWCOUNT = 0 THEN
            RAISE_APPLICATION_ERROR(-20003, 'Destination account not found.');
        END IF;
        INSERT INTO Transactions (TransactionID, AccountID, TransactionDate, Amount, TransactionType)
        VALUES (5, v_from_account, SYSDATE, -v_amount, 'Transfer');
        INSERT INTO Transactions (TransactionID, AccountID, TransactionDate, Amount, TransactionType)
        VALUES (6, v_to_account, SYSDATE, v_amount, 'Transfer');
        COMMIT;
        DBMS_OUTPUT.PUT_LINE('Fund transfer completed successfully.');
    EXCEPTION
        WHEN OTHERS THEN
            ROLLBACK;
            DBMS_OUTPUT.PUT_LINE('Error during transfer: ' || SQLERRM);
    END;
END;
/

-- Scenario 2: Manage errors when updating employee salaries.
DECLARE
    v_employee_id NUMBER := 2;
    v_increase_percent NUMBER := 10;
BEGIN
    BEGIN
        UPDATE Employees
        SET Salary = Salary + (Salary * v_increase_percent / 100)
        WHERE EmployeeID = v_employee_id;
        IF SQL%ROWCOUNT = 0 THEN
            RAISE_APPLICATION_ERROR(-20004, 'Employee not found.');
        END IF;
        COMMIT;
        DBMS_OUTPUT.PUT_LINE('Salary updated successfully for employee ID ' || v_employee_id);
    EXCEPTION
        WHEN OTHERS THEN
            ROLLBACK;
            DBMS_OUTPUT.PUT_LINE('Salary update failed: ' || SQLERRM);
    END;
END;
/

-- Scenario 3: Ensure data integrity when adding a new customer.
DECLARE
    v_new_customer_id NUMBER := 5;
    v_name VARCHAR2(100) := 'Samuel Reed';
    v_dob DATE := TO_DATE('1978-09-18', 'YYYY-MM-DD');
    v_balance NUMBER := 2000;
BEGIN
    BEGIN
        INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified)
        VALUES (v_new_customer_id, v_name, v_dob, v_balance, SYSDATE);
        COMMIT;
        DBMS_OUTPUT.PUT_LINE('Customer added successfully.');
    EXCEPTION
        WHEN DUP_VAL_ON_INDEX THEN
            ROLLBACK;
            DBMS_OUTPUT.PUT_LINE('Customer addition failed: Duplicate CustomerID.');
        WHEN OTHERS THEN
            ROLLBACK;
            DBMS_OUTPUT.PUT_LINE('Customer addition failed: ' || SQLERRM);
    END;
END;
/

-- Exercise 3: Stored Procedures
CREATE OR REPLACE PROCEDURE process_monthly_interest AS
BEGIN
    FOR acc IN (SELECT AccountID, Balance FROM Accounts WHERE AccountType = 'Savings') LOOP
        UPDATE Accounts
        SET Balance = Balance + (Balance * 0.01), LastModified = SYSDATE
        WHERE AccountID = acc.AccountID;
    END LOOP;
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Monthly interest processed for savings accounts.');
END process_monthly_interest;
/

CREATE OR REPLACE PROCEDURE award_employee_bonus AS
BEGIN
    FOR emp IN (SELECT EmployeeID, Salary FROM Employees) LOOP
        IF emp.Salary < 65000 THEN
            UPDATE Employees
            SET Salary = Salary + 2000
            WHERE EmployeeID = emp.EmployeeID;
        END IF;
    END LOOP;
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Employee bonuses awarded based on performance criteria.');
END award_employee_bonus;
/

CREATE OR REPLACE PROCEDURE transfer_funds(p_from_account NUMBER, p_to_account NUMBER, p_amount NUMBER) AS
BEGIN
    UPDATE Accounts SET Balance = Balance - p_amount WHERE AccountID = p_from_account;
    IF SQL%ROWCOUNT = 0 THEN
        RAISE_APPLICATION_ERROR(-20005, 'Source account does not exist.');
    END IF;
    IF (SELECT Balance FROM Accounts WHERE AccountID = p_from_account) < 0 THEN
        RAISE_APPLICATION_ERROR(-20006, 'Insufficient funds in source account.');
    END IF;
    UPDATE Accounts SET Balance = Balance + p_amount WHERE AccountID = p_to_account;
    IF SQL%ROWCOUNT = 0 THEN
        RAISE_APPLICATION_ERROR(-20007, 'Destination account does not exist.');
    END IF;
    INSERT INTO Transactions (TransactionID, AccountID, TransactionDate, Amount, TransactionType)
    VALUES (7, p_from_account, SYSDATE, -p_amount, 'Transfer');
    INSERT INTO Transactions (TransactionID, AccountID, TransactionDate, Amount, TransactionType)
    VALUES (8, p_to_account, SYSDATE, p_amount, 'Transfer');
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Funds transferred via stored procedure.');
EXCEPTION
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Transfer failed: ' || SQLERRM);
END transfer_funds;
/

-- Exercise 4: Functions
CREATE OR REPLACE FUNCTION calculate_customer_age(p_customer_id NUMBER) RETURN NUMBER AS
    v_dob DATE;
    v_age NUMBER;
BEGIN
    SELECT DOB INTO v_dob FROM Customers WHERE CustomerID = p_customer_id;
    v_age := TRUNC(MONTHS_BETWEEN(SYSDATE, v_dob) / 12);
    RETURN v_age;
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        RETURN NULL;
END calculate_customer_age;
/

CREATE OR REPLACE FUNCTION calculate_monthly_installment(p_loan_amount NUMBER, p_years NUMBER, p_rate NUMBER) RETURN NUMBER AS
    v_monthly_rate NUMBER;
    v_installment NUMBER;
BEGIN
    v_monthly_rate := p_rate / 100 / 12;
    v_installment := (p_loan_amount * v_monthly_rate) / (1 - POWER(1 + v_monthly_rate, -p_years * 12));
    RETURN ROUND(v_installment, 2);
END calculate_monthly_installment;
/

CREATE OR REPLACE FUNCTION has_sufficient_balance(p_account_id NUMBER, p_amount NUMBER) RETURN VARCHAR2 AS
    v_balance NUMBER;
BEGIN
    SELECT Balance INTO v_balance FROM Accounts WHERE AccountID = p_account_id;
    IF v_balance >= p_amount THEN
        RETURN 'YES';
    ELSE
        RETURN 'NO';
    END IF;
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        RETURN 'ACCOUNT NOT FOUND';
END has_sufficient_balance;
/

-- Exercise 5: Triggers
CREATE OR REPLACE TRIGGER trg_customers_lastmodified
BEFORE UPDATE ON Customers
FOR EACH ROW
BEGIN
    :NEW.LastModified := SYSDATE;
END;
/

CREATE TABLE TransactionAudit (
    AuditID NUMBER PRIMARY KEY,
    TransactionID NUMBER,
    AccountID NUMBER,
    TransactionDate DATE,
    Amount NUMBER,
    TransactionType VARCHAR2(10),
    AuditTimestamp DATE
);

CREATE OR REPLACE TRIGGER trg_transaction_audit
AFTER INSERT OR UPDATE OR DELETE ON Transactions
FOR EACH ROW
BEGIN
    IF INSERTING THEN
        INSERT INTO TransactionAudit (AuditID, TransactionID, AccountID, TransactionDate, Amount, TransactionType, AuditTimestamp)
        VALUES (TRANSACTION_AUDIT_SEQ.NEXTVAL, :NEW.TransactionID, :NEW.AccountID, :NEW.TransactionDate, :NEW.Amount, :NEW.TransactionType, SYSDATE);
    ELSIF UPDATING THEN
        INSERT INTO TransactionAudit (AuditID, TransactionID, AccountID, TransactionDate, Amount, TransactionType, AuditTimestamp)
        VALUES (TRANSACTION_AUDIT_SEQ.NEXTVAL, :NEW.TransactionID, :NEW.AccountID, :NEW.TransactionDate, :NEW.Amount, :NEW.TransactionType, SYSDATE);
    ELSIF DELETING THEN
        INSERT INTO TransactionAudit (AuditID, TransactionID, AccountID, TransactionDate, Amount, TransactionType, AuditTimestamp)
        VALUES (TRANSACTION_AUDIT_SEQ.NEXTVAL, :OLD.TransactionID, :OLD.AccountID, :OLD.TransactionDate, :OLD.Amount, :OLD.TransactionType, SYSDATE);
    END IF;
END;
/

CREATE OR REPLACE TRIGGER trg_deposit_withdrawal_rules
BEFORE INSERT OR UPDATE ON Transactions
FOR EACH ROW
BEGIN
    IF :NEW.TransactionType = 'Withdrawal' AND :NEW.Amount > 10000 THEN
        RAISE_APPLICATION_ERROR(-20008, 'Withdrawal amount exceeds allowed limit.');
    ELSIF :NEW.TransactionType = 'Deposit' AND :NEW.Amount < 0 THEN
        RAISE_APPLICATION_ERROR(-20009, 'Deposit amount must be positive.');
    END IF;
END;
/

-- Exercise 6: Cursors
DECLARE
    CURSOR stmt_cur IS
        SELECT c.CustomerID, c.Name, a.AccountID, a.Balance
        FROM Customers c
        JOIN Accounts a ON c.CustomerID = a.CustomerID;
BEGIN
    FOR rec IN stmt_cur LOOP
        DBMS_OUTPUT.PUT_LINE('Statement for ' || rec.Name || ' (Account ' || rec.AccountID || '): Balance = ' || rec.Balance);
    END LOOP;
END;
/

DECLARE
    CURSOR fee_cur IS SELECT AccountID FROM Accounts;
BEGIN
    FOR acc IN fee_cur LOOP
        UPDATE Accounts
        SET Balance = Balance - 25, LastModified = SYSDATE
        WHERE AccountID = acc.AccountID;
    END LOOP;
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Annual fee applied to all accounts.');
END;
/

DECLARE
    CURSOR loanrate_cur IS SELECT LoanID FROM Loans;
BEGIN
    FOR ln IN loanrate_cur LOOP
        UPDATE Loans
        SET InterestRate = InterestRate + 0.25
        WHERE LoanID = ln.LoanID;
    END LOOP;
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Loan interest rates updated based on new policy.');
END;
/

-- Exercise 7: Packages
CREATE OR REPLACE PACKAGE BankOperations AS
    PROCEDURE PromoteVIP;
    PROCEDURE SendLoanReminders;
    PROCEDURE ProcessMonthlyInterest;
    FUNCTION CheckBalance(p_account_id NUMBER, p_amount NUMBER) RETURN VARCHAR2;
END BankOperations;
/
CREATE OR REPLACE PACKAGE BODY BankOperations AS
    PROCEDURE PromoteVIP IS
        v_threshold NUMBER := 10000;
    BEGIN
        FOR cust IN (SELECT CustomerID, Balance FROM Customers) LOOP
            IF cust.Balance >= v_threshold THEN
                UPDATE Customers SET Status = 'VIP' WHERE CustomerID = cust.CustomerID;
            END IF;
        END LOOP;
        COMMIT;
    END PromoteVIP;

    PROCEDURE SendLoanReminders IS
    BEGIN
        FOR due_rec IN (SELECT c.Name, l.LoanID, l.EndDate FROM Loans l JOIN Customers c ON l.CustomerID = c.CustomerID
                        WHERE l.EndDate BETWEEN SYSDATE AND SYSDATE + 30) LOOP
            DBMS_OUTPUT.PUT_LINE('Reminder: ' || due_rec.Name || ' has loan ' || due_rec.LoanID || ' due on ' || TO_CHAR(due_rec.EndDate, 'YYYY-MM-DD'));
        END LOOP;
    END SendLoanReminders;

    PROCEDURE ProcessMonthlyInterest IS
    BEGIN
        FOR acc IN (SELECT AccountID, Balance FROM Accounts WHERE AccountType = 'Savings') LOOP
            UPDATE Accounts SET Balance = Balance + (Balance * 0.01), LastModified = SYSDATE WHERE AccountID = acc.AccountID;
        END LOOP;
        COMMIT;
    END ProcessMonthlyInterest;

    FUNCTION CheckBalance(p_account_id NUMBER, p_amount NUMBER) RETURN VARCHAR2 IS
        v_balance NUMBER;
    BEGIN
        SELECT Balance INTO v_balance FROM Accounts WHERE AccountID = p_account_id;
        IF v_balance >= p_amount THEN
            RETURN 'SUFFICIENT';
        ELSE
            RETURN 'INSUFFICIENT';
        END IF;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RETURN 'ACCOUNT NOT FOUND';
    END CheckBalance;
END BankOperations;
/

-- Helper sequence for audit table
CREATE SEQUENCE TRANSACTION_AUDIT_SEQ START WITH 1 INCREMENT BY 1;

COMMIT;
