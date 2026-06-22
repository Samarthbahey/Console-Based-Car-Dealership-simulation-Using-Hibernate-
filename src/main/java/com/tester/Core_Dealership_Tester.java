package com.tester;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.pojo.*;

import java.util.Arrays;
import java.util.List;

public class Core_Dealership_Tester {

    public static void main(String[] args) {

        Configuration config = new Configuration().configure();
        System.out.println("Config loaded");

        try (SessionFactory sf = config.buildSessionFactory();
             Session session = sf.openSession()) {

            System.out.println("SessionFactory created");

            Transaction trans = session.beginTransaction();

            // 🔥 CREATE PARENT
            Core_Dealership dealership =
            	    session.get(Core_Dealership.class, "SAMARTH MOTORS");
            // 🔥 CREATE CHILD OBJECTS

            // Department
            Department d1 = new Department("D101", "Manager", "Rahul", 50000);
            Department d2 = new Department("D102", "Sales", "Amit", 30000);

            // Car
            Car c1 = new Car(1, "TATA", "NEXON", "WHITE", "SUV", "TOP", 10, 1200000);
            Car c2 = new Car(2, "HYUNDAI", "CRETA", "BLACK", "SUV", "MID", 8, 1500000);

            // Customer
            Customer cust1 = new Customer(101, "Ravi", "ravi@gmail.com",
                    "Mumbai", 9876543210L,
                    "UPI", "PAID", 1200000, 0,
                    "NEXON", "TATA", "TOP", "WHITE",
                    "PURCHASED", 50000, "DELIVERED");

            Customer cust2 = new Customer(102, "Priya", "priya@gmail.com",
                    "Pune", 9123456780L,
                    "CASH", "PENDING", 500000, 500000,
                    "CRETA", "HYUNDAI", "MID", "BLACK",
                    "BOOKED", 30000, "PENDING");

            // Supplier
            Supplier s1 = new Supplier("ABC Motors", "Suresh", "abc@gmail.com",
                    "9999999999", "Delhi",
                    "Car Parts", "Mechanical",
                    50, "2026-06-01", "COMPLETED",
                    200000, 36000,
                    "BANK", "PAID",
                    236000, 0,
                    "2026-06-10", "INV101", 5);

            Supplier s2 = new Supplier("XYZ Suppliers", "Mahesh", "xyz@gmail.com",
                    "8888888888", "Chennai",
                    "Tyres", "Accessories",
                    30, "2026-06-05", "PENDING",
                    100000, 18000,
                    "UPI", "PENDING",
                    50000, 68000,
                    "2026-06-15", "INV102", 4);

            // 🔥 SET RELATIONSHIP (MOST IMPORTANT)
            d1.setDealership(dealership);
            d2.setDealership(dealership);

            c1.setDealership(dealership);
            c2.setDealership(dealership);

            cust1.setDealership(dealership);
            cust2.setDealership(dealership);

            s1.setDealership(dealership);
            s2.setDealership(dealership);

            // 🔥 ADD TO LISTS
            List<Department> deptList = Arrays.asList(d1, d2);
            List<Car> carList = Arrays.asList(c1, c2);
            List<Customer> custList = Arrays.asList(cust1, cust2);
            List<Supplier> suppList = Arrays.asList(s1, s2);

            dealership.setDepartments(deptList);
            dealership.setCars(carList);
            dealership.setCustomers(custList);
            dealership.setSuppliers(suppList);

            // 🔥 SAVE ONLY PARENT (CASCADE WILL HANDLE CHILDREN)
            session.save(dealership);

            trans.commit();

            System.out.println("✅ ALL DATA INSERTED SUCCESSFULLY!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}