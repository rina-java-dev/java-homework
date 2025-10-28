CREATE TABLE employee_projects (
  employee_id     NUMBER      NOT NULL,
  project_id      NUMBER      NOT NULL,
  hours_worked    NUMBER(10,2) DEFAULT 0 NOT NULL,
  role_on_project VARCHAR2(200),

  CONSTRAINT pk_employee_projects
    PRIMARY KEY (employee_id, project_id),

  CONSTRAINT fk_emp_proj_emp
    FOREIGN KEY (employee_id)
    REFERENCES employees(employee_id)
    ON DELETE CASCADE,

  CONSTRAINT fk_emp_proj_proj
    FOREIGN KEY (project_id)
    REFERENCES projects(project_id)
    ON DELETE CASCADE,

  CONSTRAINT chk_hours_nonneg
    CHECK (hours_worked >= 0)
);


