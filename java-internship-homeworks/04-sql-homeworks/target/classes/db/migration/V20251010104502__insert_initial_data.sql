ALTER SESSION SET CURRENT_SCHEMA = hr_migration;

INSERT INTO regions (region_id, region_name) VALUES (1, 'Europe');
INSERT INTO regions (region_id, region_name) VALUES (2, 'Americas');

INSERT INTO countries (country_id, country_name, region_id) VALUES ('IT', 'Italy', 1);
INSERT INTO countries (country_id, country_name, region_id) VALUES ('US', 'United States of America', 2);
INSERT INTO countries (country_id, country_name, region_id) VALUES ('UK', 'United Kingdom', 1);

INSERT INTO locations (location_id, street_address, postal_code, city, state_province, country_id)
VALUES (1000, '1297 Via Cola di Rie', '00989', 'Roma', NULL, 'IT');
INSERT INTO locations (location_id, street_address, postal_code, city, state_province, country_id)
VALUES (1100, '93091 Calle della Testa', '10934', 'Venice', NULL, 'IT');


INSERT INTO departments (department_id, department_name, manager_id, location_id)
VALUES (10, 'Administration', NULL, 1000);
INSERT INTO departments (department_id, department_name, manager_id, location_id)
VALUES (20, 'Marketing', NULL, 1100);

INSERT INTO jobs (job_id, job_title, min_salary, max_salary)
VALUES ('AD_PRES', 'President', 20080, 40000);
INSERT INTO jobs (job_id, job_title, min_salary, max_salary)
VALUES ('AD_VP', 'Administration Vice President', 15000, 30000);

INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, hire_date,
                       job_id, salary, commission_pct, manager_id, department_id)
VALUES (100, 'Steven', 'King', 'SKING', '515.123.4567',
        TO_DATE('17-06-2003', 'dd-MM-yyyy'), 'AD_PRES', 24000, NULL, NULL, 10);

INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, hire_date,
                       job_id, salary, commission_pct, manager_id, department_id)
VALUES (101, 'Neena', 'Kochhar', 'NKOCHHAR', '515.123.4568',
        TO_DATE('21-09-2005', 'dd-MM-yyyy'), 'AD_VP', 17000, NULL, 100, 10);

UPDATE departments SET manager_id = 100 WHERE department_id = 10;
UPDATE departments SET manager_id = 101 WHERE department_id = 20;

INSERT INTO job_history (employee_id, start_date, end_date, job_id, department_id)
VALUES (101,
        TO_DATE('13-01-2004', 'dd-MM-yyyy'),
        TO_DATE('20-09-2005', 'dd-MM-yyyy'),
        'AD_VP',
        10);
