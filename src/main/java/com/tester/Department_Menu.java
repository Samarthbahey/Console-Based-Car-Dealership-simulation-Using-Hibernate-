package com.tester;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.Core_Dealership;
import com.pojo.Department;
import com.util.Car_Util;

public class Department_Menu {

    public static void run(Core_Dealership dealership) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- DEPARTMENT MENU ---");
            System.out.println("1.Insert 2.View 3.Update 4.Delete 5.Back");

            int ch = sc.nextInt();

            Session session = Car_Util.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            switch (ch) {

                case 1:
                    System.out.println("Enter empdeptid:");
                    String id = sc.next();

                    System.out.println("Enter role:");
                    String role = sc.next();

                    System.out.println("Enter empname:");
                    String name = sc.next();

                    System.out.println("Enter salary:");
                    double sal = sc.nextDouble();

                    Department d = new Department(id, role, name, sal);
                    session.save(d);
                    break;

                case 2:
                    List<Department> list = session.createQuery("from Department", Department.class).list();
                    list.forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("Enter empdeptid:");
                    String uid = sc.next();

                    Department d2 = session.get(Department.class, uid);

                    if (d2 != null) {

                        System.out.println("Enter role:");
                        d2.setRole(sc.next());

                        System.out.println("Enter empname:");
                        d2.setEmpname(sc.next());

                        System.out.println("Enter salary:");
                        d2.setSalary(sc.nextDouble());

                        session.update(d2);
                    }
                    break;

                case 4:
                    System.out.println("Enter empdeptid:");
                    String did = sc.next();

                    Department d3 = session.get(Department.class, did);

                    if (d3 != null) {
                        session.delete(d3);
                    }
                    break;

                case 5:
                    session.close();
                    return;
            }

            tx.commit();
            session.close();
        }
    }
}