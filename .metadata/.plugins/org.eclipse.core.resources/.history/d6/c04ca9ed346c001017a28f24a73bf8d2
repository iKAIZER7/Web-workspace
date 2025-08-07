<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="org.hibernate.*,
					org.hibernate.query.Query,
            		org.hibernate.cfg.Configuration,
            		com.coforge.training.hibernateweb.User,
            		java.util.*, jakarta.persistence.TypedQuery"%> 
                
                
 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <title>DML-HQL</title>
</head>
<body>
<h1>DML Operations using HQL</h1>
	<hr>
     <!-- Query<?> instead of specifying Query<User> because the update and delete 
     operations do not return objects of type User. -->
	<% 
	Configuration cfg = new Configuration();
	cfg.configure("hibernate.cfg.xml");
	SessionFactory factory = cfg.buildSessionFactory();
	Session sess = factory.openSession();
	sess.beginTransaction();
	    // Update Query
	    String updateHql = "update User set password1 = :password where id = :id";
	    
	   
	    TypedQuery<?> updateQuery = sess.createQuery(updateHql);
	    updateQuery.setParameter("password", "coolieno1");
	    updateQuery.setParameter("id", 2);

	    int rowsUpdated = updateQuery.executeUpdate();
	    if (rowsUpdated > 0) {
	        out.println("Updated " + rowsUpdated + " rows.<br>");
	    }

	    // Delete Query
	    String deleteHql = "delete from User where id = :id";
	    TypedQuery<?> deleteQuery = sess.createQuery(deleteHql);
	    deleteQuery.setParameter("id", 3);

	    int rowsDeleted = deleteQuery.executeUpdate();
	    if (rowsDeleted > 0) {
	        out.println("Deleted " + rowsDeleted + " rows.<br>");
	    } else {
	        out.println("<br>No Records Found to Delete<br>");
	    }

	    sess.getTransaction().commit();
	    sess.close();
		 factory.close();
	
	%>
</body>
</html>