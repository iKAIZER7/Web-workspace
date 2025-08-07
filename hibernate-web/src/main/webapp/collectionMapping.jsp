<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ page import="java.util.*,
    				org.hibernate.*,
            		org.hibernate.cfg.Configuration,
            		com.coforge.training.hibernateweb.Employee1,org.hibernate.query.Query" %>
                
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Collection Mapping</title>
</head>
<body>
<h1> Hibernate Collection Mapping Demo</h1>
	<%
Session sess = new Configuration().configure("hibernate.cfg.xml")
.buildSessionFactory().openSession();
Transaction t = sess.beginTransaction();

Employee1 employee = new Employee1();
employee.setEmployeeId(1017);
employee.setEmployeeName("Eric");

Set<String> phoneNumbers = new HashSet<String>();
phoneNumbers.add("11111");
phoneNumbers.add("4646474");
phoneNumbers.add("57686697");

employee.setPhoneNumbers(phoneNumbers);

sess.save(employee);
out.print("Employee Data Saved Successfully");
t.commit(); 

//Retrieve records using Query Interface

Query q=sess.createQuery("from Employee1"); //HQL
List<Employee1> empList=q.list(); // stores query records in list

Iterator<Employee1> itr = empList.iterator(); /// Iterator used to traverse in collections
while (itr.hasNext()) {
 Employee1 emp = itr.next();
 out.print("<br>"+"Employee Id: " + emp.getEmployeeId()+"<br>");
 out.print("Employee Name: " + emp.getEmployeeName()+"<br>");

 // printing phone NUmbers
 Set<String> set = emp.getPhoneNumbers();
 Iterator<String> itr2 = set.iterator();
 out.print("Employee Phone Numbers:");
 while (itr2.hasNext()) {
     out.println(itr2.next()+",");
 }
out.println("<br>"+"----------------------------------------------------");
}
sess.close();
out.println("<br>"+"success");

%>
</body>
</html>