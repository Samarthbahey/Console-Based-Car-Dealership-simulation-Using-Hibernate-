package com.tester;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.Customer;
import com.pojo.Core_Dealership;
import com.util.Car_Util;

public class Test_Util_Customer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Session session = Car_Util.getSessionFactory().openSession();

        Transaction trans = session.beginTransaction();

        
        Core_Dealership dealership = new Core_Dealership();
        dealership.setDealershipname("SAMARTH MOTORS");

        System.out.println("Enter customer id:");
        int customerid = sc.nextInt();

        sc.nextLine(); 

        System.out.println("Enter customer name:");
        String customername = sc.nextLine();

        System.out.println("Enter customer email:");
        String customeremail = sc.nextLine();

        System.out.println("Enter customer address:");
        String customeraddress = sc.nextLine();

        System.out.println("Enter customer contact no:");
        long customercontactno = sc.nextLong(); 

        sc.nextLine();

        System.out.println("Enter payment type:");
        String paymenttype = sc.nextLine();

        System.out.println("Enter payment status:");
        String paymentstatus = sc.nextLine();

        System.out.println("Enter amount paid:");
        int amountpaid = sc.nextInt();

        System.out.println("Enter amount due:");
        int amountdue = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter car name:");
        String carname = sc.nextLine();

        System.out.println("Enter car brand:");
        String carbrand = sc.nextLine();

        System.out.println("Enter car model:");
        String carmodel = sc.nextLine();

        System.out.println("Enter car color:");
        String carcolor = sc.nextLine();

        System.out.println("Enter booking status:");
        String bookingstatus = sc.nextLine();

        System.out.println("Enter booking amount:");
        double bookingamount = sc.nextDouble();

        sc.nextLine();

        System.out.println("Enter delivery status:");
        String deliverystatus = sc.nextLine();

        // 🔥 CREATE CUSTOMER
        Customer customer = new Customer(
                customerid, customername, customeremail, customeraddress,
                customercontactno, paymenttype, paymentstatus,
                amountpaid, amountdue,
                carname, carbrand, carmodel, carcolor,
                bookingstatus, bookingamount, deliverystatus
        );

     
        customer.setDealership(dealership);

        session.save(dealership);
        session.save(customer);

        trans.commit();

        session.close();
        sc.close();

        Car_Util.shutdown();

        System.out.println("✅ Customer inserted successfully!");
    }
}