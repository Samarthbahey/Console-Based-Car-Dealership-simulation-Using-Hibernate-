package com.tester;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.pojo.Car;
import com.pojo.Core_Dealership;

public class Car_Tester {

    public static void main(String[] args) {

        Configuration config = new Configuration().configure();
        System.out.println("Config file loaded successfully");

        try (SessionFactory sf = config.buildSessionFactory();
             Session session = sf.openSession()) {

            System.out.println("SessionFactory created");

            Transaction trans = session.beginTransaction();

            // 🔥 Create Parent
            Core_Dealership dealership = new Core_Dealership();
            dealership.setDealershipname("SAMARTH MOTORS");

            // 🔥 Create Car
            Car cr = new Car(1, "TATA", "NEXON", "WHITE",
                    "COMPACT SUV", "TOP", 12, 1200000);

            // 🔥 Set Relationship
            cr.setDealership(dealership);

            // 🔥 OPTIONAL BUT BEST PRACTICE (bidirectional sync)
            dealership.getCars().add(cr);

            // Save (you can save only parent if cascade works properly)
            session.save(dealership);
            session.save(cr);

            trans.commit();

            System.out.println("✅ Data inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}