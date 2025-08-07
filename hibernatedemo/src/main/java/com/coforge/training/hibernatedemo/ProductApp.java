package com.coforge.training.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/*
 * Hibernate program to save Product Object using XML Configuration
 */

public class ProductApp {

	public static void main(String[] args) {
		Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
    	SessionFactory sf=cfg.buildSessionFactory();
    	
    	Session session=sf.openSession();
    	Transaction t=session.beginTransaction();
    	
    	
    	Product p1=new Product("MSI","Laptop",2500000.0f);
    	
    	 
    	 session.persist(p1);
    	 t.commit();
    	 
    	
    	 
        System.out.println( "Data Successfully Saved to Database." );
        session.close();
        sf.close();

	}

}
