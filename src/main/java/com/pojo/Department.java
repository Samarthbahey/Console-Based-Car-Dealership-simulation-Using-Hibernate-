package com.pojo;

import javax.persistence.*;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @Column(name = "emp_dept_id")
    private String empdeptid;

    @Column(name = "role")
    private String role;

    @Column(name = "emp_name")
    private String empname;

    @Column(name = "salary")
    private double salary;

    @ManyToOne
    @JoinColumn(name = "dealership_name")   // FK
    private Core_Dealership dealership;

    // Default Constructor
    public Department() {
        super();
    }

    // Parameterized Constructor
    public Department(String empdeptid, String role, String empname, double salary) {
        super();
        this.empdeptid = empdeptid;
        this.role = role;
        this.empname = empname;
        this.salary = salary;
    }

    // 🔥 IMPORTANT (MISSING IN YOUR CODE)
    public Core_Dealership getDealership() {
        return dealership;
    }

    public void setDealership(Core_Dealership dealership) {
        this.dealership = dealership;
    }

    @Override
    public String toString() {
        return "Department [empdeptid=" + empdeptid +
                ", role=" + role +
                ", empname=" + empname +
                ", salary=" + salary + "]";
    }

    // Getters & Setters
    public String getEmpdeptid() { return empdeptid; }
    public void setEmpdeptid(String empdeptid) { this.empdeptid = empdeptid; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getEmpname() { return empname; }
    public void setEmpname(String empname) { this.empname = empname; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}