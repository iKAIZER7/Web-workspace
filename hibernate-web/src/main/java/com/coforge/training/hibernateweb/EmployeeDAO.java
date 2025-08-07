package com.coforge.training.hibernateweb;

import org.hibernate.cfg.*;
import org.hibernate.*;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

//Hibernate5 Implementation of Session Factory Object


public class EmployeeDAO {
	
	public void addEmployeeDetails(String name, String department, double salary) {
		 
        try {
            // 1. configuring hibernate
            Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
 
            // 2. create sessionfactory using HIbernate5 SSR
            SessionFactory sessionFactory = configuration.buildSessionFactory(new 
            		StandardServiceRegistryBuilder().configure().build());
 
            // 3. Get Session object
            Session session = sessionFactory.openSession();
 
            // 4. Starting Transaction
            Transaction transaction = session.beginTransaction();
            	
            // Create an Employee object
            Employee employee = new Employee();
            
            employee.setName(name);
            employee.setDepartment(department);
            employee.setSalary(salary);

           
            session.persist(employee);
            
            transaction.commit();
            System.out.println("\n\n Employee saved  Suceesfully \n");
 
        } catch (HibernateException e) {
            System.out.println(e.getMessage());
            System.out.println("error");
        }
 
    }
	
	

}
