package com.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Core_Dealership_Util {
	 private static SessionFactory sessionFactory;

	    static {
	        try {
	            sessionFactory = new Configuration().configure().buildSessionFactory();
	            System.out.println("SessionFactory created successfully");
	        } catch (Throwable ex) {
	            System.err.println("SessionFactory creation failed: " + ex);
	            throw new ExceptionInInitializerError(ex);
	        }
	    }

	    // Get SessionFactory
	    public static SessionFactory getSessionFactory() {
	        return sessionFactory;
	    }

	    // 🔥 ADD THIS (IMPORTANT)
	    public static void shutdown() {
	        if (sessionFactory != null) {
	            sessionFactory.close();
	            System.out.println("SessionFactory closed");
	        }
	    }
	}