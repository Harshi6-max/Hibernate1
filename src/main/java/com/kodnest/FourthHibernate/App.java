package com.kodnest.FourthHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
       SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
       Session session = factory.openSession();
       Transaction transaction = session.beginTransaction();
       System.out.println("Enter the id");
       Student obj = session.get(Student.class, sc.nextInt());
       if(obj!=null) {
    	   session.remove(obj);
    	   System.out.println("Student deleted successfully");
       }
       else {
    	   System.out.println("Student doesnot exist");
       }
       transaction.commit();
       session.close();
       factory.close();
       
    }
}
