package com.employee.one_to_many.Controller;

import com.employee.one_to_many.Entity.Employee;
import com.employee.one_to_many.Pojo.EmployeePojo;
import com.employee.one_to_many.Service.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private Services services;

//    @PostMapping("/add")
//    public ResponseEntity<?> addNewEmployee(@RequestBody Employee employee){
//       return ResponseEntity.ok(services.employeeInfo(employee));
//    }
    //Many-To-Many Mapping
    @PostMapping("/newEmployee")
    public ResponseEntity<?> newEmployee(@RequestBody EmployeePojo employeePojo)
    {
       return ResponseEntity.ok(services.newEmployee(employeePojo));
    }
}
