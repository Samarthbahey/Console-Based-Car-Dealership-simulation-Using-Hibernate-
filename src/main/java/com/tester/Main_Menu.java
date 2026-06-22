package com.tester;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.pojo.Core_Dealership;
import com.util.Car_Util;

public class Main_Menu {

    public static Core_Dealership dealership;

    public static void main(String[] args) {

        ensureDealershipExists();

        while (true) {
            System.out.println("\n1.Car 2.Customer 3.Department 4.Supplier 5.Exit");
            int ch = new java.util.Scanner(System.in).nextInt();

            switch (ch) {
                case 1 -> Car_Menu.run(dealership);
                case 2 -> Customer_Menu.run(dealership);
                case 3 -> Department_Menu.run(dealership);
                case 4 -> Supplier_Menu.run(dealership);
                case 5 -> System.exit(0);
            }
        }
    }

    public static void ensureDealershipExists() {

        Session session = Car_Util.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        dealership = session.get(Core_Dealership.class, "SAMARTH MOTORS");

        if (dealership == null) {
            dealership = new Core_Dealership();
            dealership.setDealershipname("SAMARTH MOTORS");
            session.save(dealership);
        }

        tx.commit();
        session.close();
    }
}