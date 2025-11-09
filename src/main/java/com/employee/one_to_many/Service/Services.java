package com.employee.one_to_many.Service;

import com.employee.one_to_many.Entity.Companies;
import com.employee.one_to_many.Entity.Employee;
import com.employee.one_to_many.Pojo.EmployeePojo;
import com.employee.one_to_many.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class Services {
    @Autowired
   private EmployeeRepo employeeRepo;
    //One-To-Many Mapping
    public Employee employeeInfo(Employee employee){
//        for (Companies company : employee.getCompanies()) {
//            company.setEmployee(employee);
//        }
       return employeeRepo.save(employee);
    }
    //Many-To-Many Mapping
    public Employee newEmployee(EmployeePojo employeePojo) {
        Employee employee = new Employee(employeePojo.getName(),employeePojo.getAge(),employeePojo.getCompanies());
        Set<Companies> companies = employeePojo.getCompanies();

        for (Companies company : companies) {
            company.getEmployee().add(employee);
        }
        return employeeRepo.save(employee);

    }
}
