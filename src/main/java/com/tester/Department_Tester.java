package com.tester;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.pojo.Department;
import com.pojo.Core_Dealership;

public class Department_Tester {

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

            // 🔥 CREATE DEPARTMENT
            Department dept = new Department("EMP101", "Sales Manager", "Alice Smith", 75000.0);

            // 🔥 SET RELATION (VERY IMPORTANT)
            dept.setDealership(dealership);

            // Save
            session.save(dealership);
            session.save(dept);

            trans.commit();

            System.out.println("✅ Department data inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}