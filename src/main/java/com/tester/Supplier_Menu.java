package com.tester;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.Core_Dealership;
import com.pojo.Supplier;
import com.util.Car_Util;

public class Supplier_Menu {

    public static void run(Core_Dealership dealership) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- SUPPLIER MENU ---");
            System.out.println("1.Insert 2.View 3.Update 4.Delete 5.Back");

            int ch = sc.nextInt();

            Session session = Car_Util.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            switch (ch) {

                case 1:
                    System.out.println("Enter supplier company name:");
                    String cname = sc.next();

                    System.out.println("Enter supplier name:");
                    String sname = sc.next();

                    System.out.println("Enter email:");
                    String email = sc.next();

                    System.out.println("Enter contact:");
                    String contact = sc.next();

                    System.out.println("Enter address:");
                    String address = sc.next();

                    System.out.println("Enter product name:");
                    String product = sc.next();

                    System.out.println("Enter category:");
                    String category = sc.next();

                    System.out.println("Enter quantity:");
                    int qty = sc.nextInt();

                    System.out.println("Enter supply date:");
                    String date = sc.next();

                    System.out.println("Enter supply status:");
                    String status = sc.next();

                    System.out.println("Enter bill amount:");
                    double bill = sc.nextDouble();

                    System.out.println("Enter gst amount:");
                    double gst = sc.nextDouble();

                    System.out.println("Enter payment mode:");
                    String mode = sc.next();

                    System.out.println("Enter payment status:");
                    String pstatus = sc.next();

                    System.out.println("Enter amount paid:");
                    double paid = sc.nextDouble();

                    System.out.println("Enter amount pending:");
                    double pending = sc.nextDouble();

                    System.out.println("Enter due date:");
                    String due = sc.next();

                    System.out.println("Enter invoice no:");
                    String invoice = sc.next();

                    System.out.println("Enter rating:");
                    int rating = sc.nextInt();

                    Supplier s = new Supplier(cname, sname, email, contact, address,
                            product, category, qty, date, status,
                            bill, gst, mode, pstatus,
                            paid, pending, due, invoice, rating);

                    session.save(s);
                    break;

                case 2:
                    List<Supplier> list = session.createQuery("from Supplier", Supplier.class).list();
                    list.forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("Enter supplier company name:");
                    String id = sc.next();

                    Supplier s2 = session.get(Supplier.class, id);

                    if (s2 != null) {

                        System.out.println("Enter supplier name:");
                        s2.setSuppliername(sc.next());

                        System.out.println("Enter email:");
                        s2.setSupplieremail(sc.next());

                        System.out.println("Enter contact:");
                        s2.setSuppliercontact(sc.next());

                        System.out.println("Enter address:");
                        s2.setSupplieraddress(sc.next());

                        System.out.println("Enter product:");
                        s2.setProductname(sc.next());

                        System.out.println("Enter category:");
                        s2.setSupplycategory(sc.next());

                        System.out.println("Enter quantity:");
                        s2.setQuantitysupplied(sc.nextInt());

                        System.out.println("Enter supply date:");
                        s2.setSupplydate(sc.next());

                        System.out.println("Enter supply status:");
                        s2.setSupplystatus(sc.next());

                        System.out.println("Enter bill amount:");
                        s2.setBillamount(sc.nextDouble());

                        System.out.println("Enter gst amount:");
                        s2.setGstamount(sc.nextDouble());

                        System.out.println("Enter payment mode:");
                        s2.setPaymentmode(sc.next());

                        System.out.println("Enter payment status:");
                        s2.setPaymentstatus(sc.next());

                        System.out.println("Enter amount paid:");
                        s2.setAmountpaid(sc.nextDouble());

                        System.out.println("Enter amount pending:");
                        s2.setAmountpending(sc.nextDouble());

                        System.out.println("Enter due date:");
                        s2.setPaymentduedate(sc.next());

                        System.out.println("Enter invoice no:");
                        s2.setInvoiceno(sc.next());

                        System.out.println("Enter rating:");
                        s2.setRating(sc.nextInt());

                        session.update(s2);
                    }
                    break;

                case 4:
                    System.out.println("Enter supplier company name:");
                    String did = sc.next();

                    Supplier s3 = session.get(Supplier.class, did);

                    if (s3 != null) {
                        session.delete(s3);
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