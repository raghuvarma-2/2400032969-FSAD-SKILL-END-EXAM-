package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Movie m = new Movie();
        m.setName("RRR");
        m.setStatus("Hit");
        m.setDate("2022");

        session.save(m);

        Query query = session.createQuery(
            "update Movie set name=?1, status=?2 where id=?3");

        query.setParameter(1, "KGF");
        query.setParameter(2, "Blockbuster");
        query.setParameter(3, 1);

        int result = query.executeUpdate();
        System.out.println("Rows updated: " + result);

        tx.commit();
        session.close();
    }
}
