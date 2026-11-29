package com.normal;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
public class Retrieve{
	public static void main(String[]args) {
		SessionFactory sessionFactory=SessionFactoryProvider.provideSessionFactory();
		Session session=sessionFactory.openSession();
		Transaction tx=session.beginTransaction();
		Student s=session.get(Student.class,101);
		if(s!=null) {
			System.out.println("Name:"+s.getName());
			System.out.println("Id:"+s.getId());
			System.out.println("Standard:"+s.getStd());
		}
		tx.commit();
		session.close();
		sessionFactory.close();
	}
}