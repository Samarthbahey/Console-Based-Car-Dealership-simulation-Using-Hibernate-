package com.tester;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.pojo.Car;
import com.pojo.Core_Dealership;
import com.util.Car_Util;

public class Car_Menu {

    public static void run(Core_Dealership dealership) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- CAR MENU ---");
            System.out.println("1.Insert 2.View 3.Update 4.Delete 5.Back");

            int ch = sc.nextInt();

            Session session = Car_Util.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            switch (ch) {

                case 1:
                    System.out.println("Enter carno:");
                    int id = sc.nextInt();

                    System.out.println("Enter brand:");
                    String brand = sc.next();

                    System.out.println("Enter name:");
                    String name = sc.next();

                    System.out.println("Enter color:");
                    String color = sc.next();

                    System.out.println("Enter type:");
                    String type = sc.next();

                    System.out.println("Enter model:");
                    String model = sc.next();

                    System.out.println("Enter stock:");
                    int stock = sc.nextInt();

                    System.out.println("Enter price:");
                    double price = sc.nextDouble();

                    Car c = new Car(id, brand, name, color, type, model, stock, price);
                    session.save(c);
                    break;

                case 2:
                    List<Car> cars = session.createQuery("from Car", Car.class).list();
                    cars.forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("Enter carno:");
                    int uid = sc.nextInt();

                    Car c2 = session.get(Car.class, uid);

                    if (c2 != null) {
                        System.out.println("Enter brand:");
                        c2.setCarbrand(sc.next());

                        System.out.println("Enter name:");
                        c2.setCarname(sc.next());

                        System.out.println("Enter color:");
                        c2.setCarcolor(sc.next());

                        System.out.println("Enter type:");
                        c2.setCartype(sc.next());

                        System.out.println("Enter model:");
                        c2.setCarmodel(sc.next());

                        System.out.println("Enter stock:");
                        c2.setAvailablecarstock(sc.nextInt());

                        System.out.println("Enter price:");
                        c2.setCarprice(sc.nextDouble());

                        session.update(c2);
                    }
                    break;

                case 4:
                    System.out.println("Enter carno:");
                    int did = sc.nextInt();

                    Car c3 = session.get(Car.class, did);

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