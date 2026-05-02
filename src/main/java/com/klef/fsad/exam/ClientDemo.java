package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // 🔹 INSERT (Persistent Object)
        Movie m1 = new Movie(1, "Pushpa", "2021", "Released");
        Movie m2 = new Movie(2, "RRR", "2022", "Released");

        session.save(m1);
        session.save(m2);

        System.out.println("Records Inserted...");

        // 🔹 UPDATE using HQL (Positional Parameters)
        String hql = "update Movie set name=?1, status=?2 where id=?3";

        Query query = session.createQuery(hql);
        query.setParameter(1, "Pushpa 2");
        query.setParameter(2, "Upcoming");
        query.setParameter(3, 1);

        int rows = query.executeUpdate();
        System.out.println(rows + " record updated...");

        tx.commit();

        session.close();
        factory.close();
    }
}