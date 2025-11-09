package com.employee.one_to_many.Pojo;

import com.employee.one_to_many.Entity.Companies;
import com.employee.one_to_many.Entity.Employee;

import java.util.List;
import java.util.Set;

public class EmployeePojo {
    private String name;
    private int age;
    private Set<Companies> companies;

    public EmployeePojo() {
    }

    public EmployeePojo(String name, int age, Set<Companies> companies) {
        this.name = name;
        this.age = age;
        this.companies = companies;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Set<Companies> getCompanies() {
        return companies;
    }

    public void setCompanies(Set<Companies> companies) {
        this.companies = companies;
    }
}
