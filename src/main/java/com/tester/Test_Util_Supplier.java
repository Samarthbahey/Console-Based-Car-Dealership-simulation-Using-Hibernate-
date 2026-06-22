package com.tester;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.Supplier;
import com.pojo.Core_Dealership;
import com.util.Car_Util;

public class Test_Util_Supplier {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Session session = Car_Util.getSessionFactory().openSession();

        Transaction trans = session.beginTransaction();

        // 🔥 CREATE PARENT
        Core_Dealership dealership = new Core_Dealership();
        dealership.setDealershipname("SAMARTH MOTORS");

        System.out.println("Enter supplier company name:");
        String suppliercompanyname = sc.nextLine();

        System.out.println("Enter supplier name:");
        String suppliername = sc.nextLine();

        System.out.println("Enter supplier email:");
        String supplieremail = sc.nextLine();

        System.out.println("Enter supplier contact:");
        String suppliercontact = sc.nextLine();

        System.out.println("Enter supplier address:");
        String supplieraddress = sc.nextLine();

        System.out.println("Enter product name:");
        String productname = sc.nextLine();

        System.out.println("Enter supply category:");
        String supplycategory = sc.nextLine();

        System.out.println("Enter quantity supplied:");
        int quantitysupplied = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter supply date:");
        String supplydate = sc.nextLine();

        System.out.println("Enter supply status:");
        String supplystatus = sc.nextLine();

        System.out.println("Enter bill amount:");
        double billamount = sc.nextDouble();

        System.out.println("Enter gst amount:");
        double gstamount = sc.nextDouble();

        sc.nextLine();

        System.out.println("Enter payment mode:");
        String paymentmode = sc.nextLine();

        System.out.println("Enter payment status:");
        String paymentstatus = sc.nextLine();

        System.out.println("Enter amount paid:");
        double amountpaid = sc.nextDouble();

        System.out.println("Enter amount pending:");
        double amountpending = sc.nextDouble();

        sc.nextLine();

        System.out.println("Enter payment due date:");
        String paymentduedate = sc.nextLine();

        System.out.println("Enter invoice no:");
        String invoiceno = sc.nextLine();

        System.out.println("Enter rating:");
        int rating = sc.nextInt();

        // 🔥 CREATE SUPPLIER
        Supplier supplier = new Supplier(
                suppliercompanyname, suppliername, supplieremail, suppliercontact,
                supplieraddress, productname, supplycategory, quantitysupplied,
                supplydate, supplystatus, billamount, gstamount,
                paymentmode, paymentstatus, amountpaid, amountpending,
                paymentduedate, invoiceno, rating
        );

        // 🔥 SET RELATION (VERY IMPORTANT)
        supplier.setDealership(dealership);

        // Save
        session.save(dealership);
        session.save(supplier);

        trans.commit();

        session.close();
        sc.close();

        Car_Util.shutdown();

        System.out.println("✅ Supplier inserted successfully!");
    }
}