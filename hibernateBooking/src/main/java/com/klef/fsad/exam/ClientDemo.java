package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // 🔹 INSERT
        Booking b1 = new Booking("Charan", "Deluxe", 2000);
        session.save(b1);

        tx.commit();

        // 🔹 FETCH ALL (HQL)
        List<Booking> list = session.createQuery("FROM Booking", Booking.class).list();

        System.out.println("---- All Bookings ----");
        for (Booking b : list) {
            System.out.println(b.getId() + " " + b.getCustomerName() + " " + b.getPrice());
        }

        // 🔹 HQL WHERE
        Query<Booking> q1 = session.createQuery(
                "FROM Booking WHERE customerName = :name", Booking.class);
        q1.setParameter("name", "Charan");

        System.out.println("---- Filtered ----");
        for (Booking b : q1.list()) {
            System.out.println(b.getCustomerName());
        }

        // 🔹 UPDATE
        tx = session.beginTransaction();

        Query q2 = session.createQuery(
                "UPDATE Booking SET price = :p WHERE id = :id");
        q2.setParameter("p", 3000);
        q2.setParameter("id", 1);

        q2.executeUpdate();
        tx.commit();

        // 🔹 DELETE
        tx = session.beginTransaction();

        Query q3 = session.createQuery(
                "DELETE FROM Booking WHERE id = :id");
        q3.setParameter("id", 1);

        q3.executeUpdate();
        tx.commit();

        // 🔹 AGGREGATE
        Long count = (Long) session.createQuery(
                "SELECT COUNT(*) FROM Booking").uniqueResult();

        System.out.println("Total bookings: " + count);

        session.close();
        sf.close();
    }
}