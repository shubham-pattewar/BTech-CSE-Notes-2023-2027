package com.example.main;

 

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.entity.Student;
import com.example.util.HibernateUtil;

public class App {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        // 1️ CREATE
        Transaction tx = session.beginTransaction();
        Student s1 = new Student("sammy", "sammy@gmail.com", 30);
        session.save(s1);
        tx.commit();
        System.out.println("Student added: " + s1);

//        // 2️ READ
        Student s2 = session.get(Student.class, s1.getId());
        System.out.println("Fetched   Student: " + s2);

        // 3️⃣ UPDATE
        tx = session.beginTransaction();
        s2.setEmail("vikram.masurkar@gmail.com");
        session.update(s2);
        tx.commit();
        System.out.println("Student updated: " + s2);

        
        // 4️⃣ DELETE
        tx = session.beginTransaction();
        session.delete(s2);
        tx.commit();
        System.out.println("Student deleted.");
    
        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}
