package com.tester;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.pojo.Customer;
import com.pojo.Core_Dealership;

public class Customer_Tester {

    public static void main(String[] args) {

        Configuration config = new Configuration().configure();
        System.out.println("Config file loaded successfully");

        try (SessionFactory sf = config.buildSessionFactory();
             Session session = sf.openSession()) {

            System.out.println("SessionFactory created");

            Transaction trans = session.beginTransaction();

            // 🔥 CREATE PARENT
            Core_Dealership dealership = new Core_Dealership();
            dealership.setDealershipname("SAMARTH MOTORS");

            // 🔥 CREATE CUSTOMER
            Customer customer = new Customer(
                    101,
                    "John Doe",
                    "john.doe@example.com",
                    "New York",
                    9876543210L,   // ✅ FIXED (long)
                    "CREDIT CARD",
                    "PAID",
                    50000,
                    0,
                    "Nexon",
                    "TATA",
                    "2024-XZX",
                    "WHITE",
                    "PURCHASED",
                    50000.0,
                    "DELIVERED"
            );

            // 🔥 SET RELATION (MOST IMPORTANT)
            customer.setDealership(dealership);

            // Save
            session.save(dealership);
            session.save(customer);

            trans.commit();

            System.out.println("✅ Customer data inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}