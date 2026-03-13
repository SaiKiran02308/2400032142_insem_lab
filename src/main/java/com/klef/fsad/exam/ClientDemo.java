
package com.klef.fsad.exam;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Transactional
public class ClientDemo implements CommandLineRunner {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void run(String... args) throws Exception {

        // I. Insert records using persistent object
        Ticket t1 = new Ticket("Login Issue","OPEN", LocalDate.now());
        Ticket t2 = new Ticket("Payment Failure","OPEN", LocalDate.now());

        entityManager.persist(t1);
        entityManager.persist(t2);

        System.out.println("Records Inserted Successfully");

        Long id = t1.getId();

        // II. Update Name and Status using HQL positional parameters
        String hql = "update Ticket set name=?1, status=?2 where id=?3";

        int updated = entityManager.createQuery(hql)
                .setParameter(1,"Login Fixed")
                .setParameter(2,"RESOLVED")
                .setParameter(3,id)
                .executeUpdate();

        System.out.println("Rows Updated : " + updated);
    }
}
