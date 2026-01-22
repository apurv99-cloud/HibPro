package com.apurv;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

public class Main {
    public static void main(String [] a){


        Laptop l1 = new Laptop();
        l1.setLid(1);
        l1.setBrand("Hp");
        l1.setModel("Inspiron");
        l1.setRam(16);

        Laptop l2 = new Laptop();
        l2.setLid(2);
        l2.setBrand("Dell");
        l2.setModel("Victus");
        l2.setRam(8);

        Alien a1 = new Alien();
        a1.setAid(101);
        a1.setAname("Apurv");
        a1.setTech("Java");

        l1.setAlien(a1);
        l2.setAlien(a1);
        a1.setLaptops(Arrays.asList(l1,l2));

        // combine everything in one line
        SessionFactory sf = new Configuration()
                .addAnnotatedClasses(com.apurv.Alien.class)
                .addAnnotatedClasses(com.apurv.Laptop.class)
                .configure()
                .buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();

        session.persist(l1);
        session.persist(l2);
        session.persist(a1);
        transaction.commit();
        // to get data, we don't need any transcation


        session.close();
        sf.close();




//        System.out.println(s1);


//        System.out.println(s1);

    }
        }