package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

	public static void main(String[] args) {

        System.out.println("STARTING PROJECT...");

        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Library lib = new Library(
                "Hibernate Book",
                "ORM Framework Guide",
                new Date(),
                "Available"
        );

        session.save(lib);

        tx.commit();
        session.close();

        System.out.println("Inserted Successfully! ID = " + lib.getId());

        factory.close();
    }
}