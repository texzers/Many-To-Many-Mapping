package com.employee.one_to_many.Repository;

import com.employee.one_to_many.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {
}
