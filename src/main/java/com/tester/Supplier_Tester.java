package com.tester;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.pojo.Supplier;
import com.pojo.Core_Dealership;

public class Supplier_Tester {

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

            // 🔥 CREATE SUPPLIER
            Supplier supplier = new Supplier(
                    "TATA Motors Ltd",
                    "Ratan Tata",
                    "contact@tatamotors.com",
                    "18002097979",
                    "Mumbai",
                    "Nexon SUV Cars",
                    "Automobile Manufacturing",
                    50,
                    "2026-06-18",
                    "COMPLETED",
                    50000000.0,
                    9000000.0,
                    "RTGS",
                    "PAID",
                    59000000.0,
                    0.0,
                    "2026-07-15",
                    "INV-TATA-2026-001",
                    5
            );

            // 🔥 SET RELATION (VERY IMPORTANT)
            supplier.setDealership(dealership);

            // Save
            session.save(dealership);
            session.save(supplier);

            trans.commit();

            System.out.println("✅ Supplier data inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}