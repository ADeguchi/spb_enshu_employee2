CREATE TABLE employee (
	employee_id INT AUTO_INCREMENT PRIMARY KEY,
	employee_name VARCHAR(100),
	department_id INT,
	mail_address VARCHAR(100)
);

CREATE TABLE department_m (
	department_id INT PRIMARY KEY,
	department_name VARCHAR(100)
);