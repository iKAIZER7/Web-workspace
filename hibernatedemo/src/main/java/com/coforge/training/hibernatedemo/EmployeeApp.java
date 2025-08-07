package com.coforge.training.hibernatedemo;

import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;

import org.hibernate.Transaction;

/**
 * Hibernate program to persist Employee Object using XML Configuration
 *
 */
public class EmployeeApp 
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
    	SessionFactory sf=cfg.buildSessionFactory();
    	
    	Session session=sf.openSession();
    	Transaction t=session.beginTransaction();
    	 Employee e1=new Employee();
    	 e1.setId(106);
    	 e1.setFirstName("Till");
    	 e1.setLastName("Badmosh");
    	 e1.setDept("Java");
    	 e1.setSalary(80000.0f);
    	 
    	 session.persist(e1);
    	 t.commit();
    	
    	 
        System.out.println( "Data Successfully Saved to Database." );
        session.close();
        sf.close();
    }
}
