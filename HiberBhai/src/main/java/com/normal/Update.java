package com.normal;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class Update{
	public static void main(String[]args) {
		SessionFactory sessionFactory=SessionFactoryProvider.provideSessionFactory();
		Session session=sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		Student s=session.get(Student.class,101);
		if(s!=null) {
			s.setName("Harsha");
			s.setStd(6);
			session.persist(s);
		}else {
			System.out.println("Student is not found");
		}
		tx.commit();
		session.close();
		sessionFactory.close();
	}
}