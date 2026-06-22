package com.pojo;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "core_dealership")
public class Core_Dealership {

    @Id
    @Column(name = "dealership_name")
    private String dealershipname;

    @OneToMany(mappedBy = "dealership", cascade = CascadeType.ALL)
    private List<Department> departments = new ArrayList<>();

    @OneToMany(mappedBy = "dealership", cascade = CascadeType.ALL)
    private List<Car> cars = new ArrayList<>();

    @OneToMany(mappedBy = "dealership", cascade = CascadeType.ALL)
    private List<Customer> customers = new ArrayList<>();

    @OneToMany(mappedBy = "dealership", cascade = CascadeType.ALL)
    private List<Supplier> suppliers = new ArrayList<>();

    // Default Constructor
    public Core_Dealership() {
        super();
    }

    // Parameterized Constructor
    public Core_Dealership(String dealershipname, List<Department> departments,
                           List<Car> cars, List<Customer> customers, List<Supplier> suppliers) {
        super();
        this.dealershipname = dealershipname;
        this.departments = departments;
        this.cars = cars;
        this.customers = customers;
        this.suppliers = suppliers;
    }

    // Getters and Setters
    public String getDealershipname() {
        return dealershipname;
    }

    public void setDealershipname(String dealershipname) {
        this.dealershipname = dealershipname;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Supplier> getSuppliers() {
        return suppliers;
    }

    public void setSuppliers(List<Supplier> suppliers) {
        this.suppliers = suppliers;
    }

    // toString
    @Override
    public String toString() {
        return "Core_Dealership [dealershipname=" + dealershipname +
                ", departments=" + departments +
                ", cars=" + cars +
                ", customers=" + customers +
                ", suppliers=" + suppliers + "]";
    }
}