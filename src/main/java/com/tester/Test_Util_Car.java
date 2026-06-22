package com.tester;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.Car;
import com.pojo.Core_Dealership;
import com.util.Car_Util;

public class Test_Util_Car {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Session session = Car_Util.getSessionFactory().openSession();

        Transaction trans = session.beginTransaction();

        // 🔥 CREATE PARENT
        Core_Dealership dealership = new Core_Dealership();
        dealership.setDealershipname("SAMARTH MOTORS");

        System.out.println("Enter carno:");
        int carno = sc.nextInt();

        System.out.println("Enter car brand:");
        String carbrand = sc.next();

        System.out.println("Enter car name:");
        String carname = sc.next();

        System.out.println("Enter car color:");
        String carcolor = sc.next();

        System.out.println("Enter car type:");
        String cartype = sc.next();

        System.out.println("Enter car model:");
        String carmodel = sc.next();

        System.out.println("Enter available car stock:");
        int availablecarstock = sc.nextInt();

        System.out.println("Enter car price:");
        double carprice = sc.nextDouble();

        // 🔥 CREATE CAR
        Car cr = new Car(carno, carbrand, carname, carcolor,
                cartype, carmodel, availablecarstock, carprice);

        // 🔥 SET RELATION (VERY IMPORTANT)
        cr.setDealership(dealership);

        // Save
        session.save(dealership);
        session.save(cr);

        trans.commit();

        session.close();
        sc.close();

        // 🔥 Close SessionFactory
        Car_Util.shutdown();

        System.out.println("✅ Data inserted successfully!");
    }
}