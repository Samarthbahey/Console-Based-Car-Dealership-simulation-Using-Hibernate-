package com.tester;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.pojo.Core_Dealership;
import com.pojo.Customer;
import com.util.Car_Util;

public class Customer_Menu {

    public static void run(Core_Dealership dealership) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1.Insert 2.View 3.Update 4.Delete 5.Back");

            int ch = sc.nextInt();

            Session session = Car_Util.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            switch (ch) {

                case 1:
                    System.out.println("Enter customer id:");
                    int id = sc.nextInt();

                    System.out.println("Enter name:");
                    String name = sc.next();

                    System.out.println("Enter email:");
                    String email = sc.next();

                    System.out.println("Enter address:");
                    String address = sc.next();

                    System.out.println("Enter contact:");
                    int contact = sc.nextInt();

                    System.out.println("Enter payment type:");
                    String ptype = sc.next();

                    System.out.println("Enter payment status:");
                    String pstatus = sc.next();

                    System.out.println("Enter amount paid:");
                    int paid = sc.nextInt();

                    System.out.println("Enter amount due:");
                    int due = sc.nextInt();

                    System.out.println("Enter car name:");
                    String cname = sc.next();

                    System.out.println("Enter car brand:");
                    String cbrand = sc.next();

                    System.out.println("Enter car model:");
                    String cmodel = sc.next();

                    System.out.println("Enter car color:");
                    String ccolor = sc.next();

                    System.out.println("Enter booking status:");
                    String bstatus = sc.next();

                    System.out.println("Enter booking amount:");
                    double bamt = sc.nextDouble();

                    System.out.println("Enter delivery status:");
                    String dstatus = sc.next();

                    Customer c = new Customer(id, name, email, address, contact,
                            ptype, pstatus, paid, due,
                            cname, cbrand, cmodel, ccolor,
                            bstatus, bamt, dstatus);

                    session.save(c);
                    break;

                case 2:
                    List<Customer> list = session.createQuery("from Customer", Customer.class).list();
                    list.forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("Enter customer id:");
                    int uid = sc.nextInt();

                    Customer c2 = session.get(Customer.class, uid);

                    if (c2 != null) {

                        System.out.println("Enter name:");
                        c2.setCustomername(sc.next());

                        System.out.println("Enter email:");
                        c2.setCustomeremail(sc.next());

                        System.out.println("Enter address:");
                        c2.setCustomeraddress(sc.next());

                        System.out.println("Enter contact:");
                        c2.setCustomercontactno(sc.nextInt());

                        System.out.println("Enter payment type:");
                        c2.setPaymenttype(sc.next());

                        System.out.println("Enter payment status:");
                        c2.setPaymentstatus(sc.next());

                        System.out.println("Enter amount paid:");
                        c2.setAmountpaid(sc.nextInt());

                        System.out.println("Enter amount due:");
                        c2.setAmountdue(sc.nextInt());

                        System.out.println("Enter car name:");
                        c2.setCarname(sc.next());

                        System.out.println("Enter car brand:");
                        c2.setCarbrand(sc.next());

                        System.out.println("Enter car model:");
                        c2.setCarmodel(sc.next());

                        System.out.println("Enter car color:");
                        c2.setCarcolor(sc.next());

                        System.out.println("Enter booking status:");
                        c2.setBookingstatus(sc.next());

                        System.out.println("Enter booking amount:");
                        c2.setBookingamount(sc.nextDouble());

                        System.out.println("Enter delivery status:");
                        c2.setDeliverystatus(sc.next());

                        session.update(c2);
                    }
                    break;

                case 4:
                    System.out.println("Enter customer id:");
                    int did = sc.nextInt();

                    Customer c3 = session.get(Customer.class, did);

                    if (c3 != null) {
                        session.delete(c3);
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