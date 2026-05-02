package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class ClientDemo {
    public static void main(String[] args) {

        // Build SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Course.class)
                .buildSessionFactory();

        // Create Session
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Create Object
        Course course = new Course();
        course.setName("Hibernate");
        course.setDescription("ORM Framework");
        course.setDate(LocalDate.now()); // ✅ FIXED
        course.setStatus("Active");

        // Save Object (Hibernate 6 way)
        session.persist(course);

        tx.commit();
        session.close();

        Long id = course.getId(); // ✅ Correct way

        System.out.println("Inserted ID: " + id);

        // Fetch Data
        Session session2 = factory.openSession();
        Course c = session2.get(Course.class, id);

        System.out.println("Name: " + c.getName());

        session2.close();
        factory.close();
    }
}