package com.employee.one_to_many.Entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private int age;

//    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
//    private List<Companies> companies ;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name="employee_company", joinColumns = @JoinColumn(name ="employee_id"),
    inverseJoinColumns = @JoinColumn(name="company_id"))
    private Set<Companies> companies = new HashSet<>();

    public Employee() {
    }


    public Employee(String name, int age, Set<Companies> companies) {
        this.name = name;
        this.age = age;
        this.companies = companies;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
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
    public void setCompanies(Set<Companies> companies)
    {
        this.companies = companies;
    }
}
