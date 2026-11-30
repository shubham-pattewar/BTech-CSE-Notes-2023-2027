package com.example.main;

 

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.example.entity.Student;
import com.example.util.HibernateUtil;

public class CacheDemo {
    public static void main(String[] args) {
        SessionFactory factory = HibernateUtil.getSessionFactory();

        // First Session
        Session session1 = factory.openSession();
        Student student1 = session1.get(Student.class, 1);
        System.out.println("First session student: " + student1);
        session1.close();

        // Second Session (should hit cache)
        Session session2 = factory.openSession();
        Student student2 = session2.get(Student.class, 1);
        System.out.println("Second session student: " + student2);
        session2.close();

        HibernateUtil.shutdown();
    }
}
