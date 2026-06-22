package com.tester;

import java.util.*;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.*;
import com.util.Car_Util;

public class Test_Util_Core_Dealership {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Session session = Car_Util.getSessionFactory().openSession();

        Transaction trans = session.beginTransaction();

        System.out.println("Enter dealership name:");
        String dealershipname = sc.next();

        // 🔥 CREATE PARENT
        Core_Dealership dealership = new Core_Dealership();
        dealership.setDealershipname(dealershipname);

        // 🔥 SAMPLE CHILD DATA (you can also take input if needed)

        Department d1 = new Department("D101", "Manager", "Rahul", 50000);
        Car c1 = new Car(1, "TATA", "NEXON", "WHITE", "SUV", "TOP", 10, 1200000);
        Customer cust1 = new Customer(101, "Ravi", "ravi@gmail.com",
                "Mumbai", 9876543210L,
                "UPI", "PAID", 1200000, 0,
                "NEXON", "TATA", "TOP", "WHITE",
                "PURCHASED", 50000, "DELIVERED");

        Supplier s1 = new Supplier("ABC Motors", "Suresh", "abc@gmail.com",
                "9999999999", "Delhi",
                "Car Parts", "Mechanical",
                50, "2026-06-01", "COMPLETED",
                200000, 36000,
                "BANK", "PAID",
                236000, 0,
                "2026-06-10", "INV101", 5);

        // 🔥 SET RELATION (MOST IMPORTANT)
        d1.setDealership(dealership);
        c1.setDealership(dealership);
        cust1.setDealership(dealership);
        s1.setDealership(dealership);

        // 🔥 ADD TO LISTS
        dealership.setDepartments(Arrays.asList(d1));
        dealership.setCars(Arrays.asList(c1));
        dealership.setCustomers(Arrays.asList(cust1));
        dealership.setSuppliers(Arrays.asList(s1));

        // 🔥 SAVE ONLY PARENT (CASCADE)
        session.save(dealership);

        trans.commit();

        session.close();
        sc.close();

        Car_Util.shutdown();

        System.out.println("✅ Dealership with full data inserted successfully!");
    }
}