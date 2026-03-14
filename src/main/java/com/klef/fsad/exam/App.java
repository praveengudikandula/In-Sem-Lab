package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;
import com.klef.fsad.exam.*;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Movie.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Movie movie = new Movie("RRR", new Date(), "Released", "Rajamouli", 9.0);
        session.save(movie);

        tx.commit();
        session.close();

        System.out.println("Movie inserted successfully");

        // UPDATE USING HQL
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        String hql = "update Movie set name=:name, status=:status where id=:id";

        Query query = session2.createQuery(hql);
        query.setParameter("name", "RRR Updated");
        query.setParameter("status", "Blockbuster");
        query.setParameter("id", 1);

        int result = query.executeUpdate();

        tx2.commit();
        session2.close();

        System.out.println("Records Updated: " + result);

        factory.close();

    }
}
