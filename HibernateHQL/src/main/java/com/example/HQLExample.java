package com.example;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HQLExample {

    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();

        // Sorting
        System.out.println("Sorting Example");

        Query<Student> q1 =
                session.createQuery("FROM Student ORDER BY marks DESC", Student.class);

        List<Student> list = q1.list();

        for(Student s : list) {
            System.out.println(s.getName()+" "+s.getMarks());
        }

        // Pagination
        System.out.println("\nPagination Example");

        Query<Student> q2 =
                session.createQuery("FROM Student", Student.class);

        q2.setFirstResult(0);
        q2.setMaxResults(3);

        List<Student> list2 = q2.list();

        for(Student s : list2) {
            System.out.println(s.getName());
        }

        // Aggregate
        System.out.println("\nAggregate Example");

        Query<Double> q3 =
                session.createQuery("SELECT AVG(marks) FROM Student", Double.class);

        Double avg = q3.uniqueResult();

        System.out.println("Average Marks: " + avg);

        session.close();
    }
}