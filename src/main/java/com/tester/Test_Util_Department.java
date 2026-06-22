package com.tester;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.Department;
import com.pojo.Core_Dealership;
import com.util.Car_Util;

public class Test_Util_Department {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Session session = Car_Util.getSessionFactory().openSession();

        Transaction trans = session.beginTransaction();

        // 🔥 CREATE PARENT
        Core_Dealership dealership = new Core_Dealership();
        dealership.setDealershipname("SAMARTH MOTORS");

        System.out.println("Enter employee department id:");
        String empdeptid = sc.next();

        sc.nextLine(); // buffer fix

        System.out.println("Enter role:");
        String role = sc.nextLine();

        System.out.println("Enter employee name:");
        String empname = sc.nextLine();

        System.out.println("Enter salary:");
        double salary = sc.nextDouble();

        // 🔥 CREATE DEPARTMENT
        Department dept = new Department(empdeptid, role, empname, salary);

        // 🔥 SET RELATION (VERY IMPORTANT)
        dept.setDealership(dealership);

        // Save
        session.save(dealership);
        session.save(dept);

        trans.commit();

        session.close();
        sc.close();

        Car_Util.shutdown();

        System.out.println("✅ Department inserted successfully!");
    }
}