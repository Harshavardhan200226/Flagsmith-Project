package com.normal;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class AddingEntryDemo {
public static void main(String[]args) {
	SessionFactory sessionFactory=SessionFactoryProvider.provideSessionFactory();
	Session session=sessionFactory.openSession();
	try {
	session.beginTransaction();
	StudentBhanenu st=new StudentBhanenu("Harsha","Vardhan","harsha@gmail.com");
	StudentGFGDetail detail= new StudentGFGDetail("GFG College",20);
	st.setStudentGFGDetail(detail);
	session.persist(st);
	session.getTransaction().commit();
	System.out.println("Entry added successfully");
	}
 catch (Exception e) {
    if (session.getTransaction() != null) {
        session.getTransaction().rollback();
    }
    e.printStackTrace();
} 
	finally {
    session.close();
    sessionFactory.close();
		}
	}
}
