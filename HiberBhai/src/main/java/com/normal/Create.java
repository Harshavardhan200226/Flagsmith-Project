package com.normal;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
class Create{
	public static void main(String[]args) {
		SessionFactory sessionFactory=SessionFactoryProvider.provideSessionFactory();
		Session session=sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		System.out.println("Hi,I am a Student");
		Student s=new Student(101, "Harsha",2);
		session.persist(s);
		tx.commit();
		session.close();
		sessionFactory.close();
	}
}
