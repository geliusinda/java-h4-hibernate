package org.example.service;

import org.example.Database;
import org.example.model.Planet;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class PlanetCrudService {
    public String create(String id, String name) {
        validateId(id);
        validateName(name);

        Transaction transaction = null;

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Planet planet = new Planet(id.trim(), name.trim());
            session.persist(planet);

            transaction.commit();
            return planet.getId();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    public Planet getById(String id) {
        validateId(id);

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            Planet planet = session.find(Planet.class, id.trim());

            if (planet == null) {
                throw new RuntimeException("Planet with id " + id + " was not found");
            }

            return planet;
        }
    }

    public void setName(String id, String name) {
        validateId(id);
        validateName(name);

        Transaction transaction = null;

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Planet planet = session.find(Planet.class, id.trim());

            if (planet == null) {
                throw new RuntimeException("Planet with id " + id + " was not found");
            }

            planet.setName(name.trim());

            transaction.commit();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    public void deleteById(String id) {
        validateId(id);

        Transaction transaction = null;

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Planet planet = session.find(Planet.class, id.trim());

            if (planet == null) {
                throw new RuntimeException("Planet with id " + id + " was not found");
            }

            session.remove(planet);

            transaction.commit();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    public List<Planet> listAll() {
        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            return session.createQuery("from Planet order by id", Planet.class).list();
        }
    }

    private void validateId(String id) {
        if (id == null) {
            throw new IllegalArgumentException("Planet id cannot be null");
        }

        String trimmedId = id.trim();

        if (trimmedId.isEmpty() || !trimmedId.matches("^[A-Z0-9]+$")) {
            throw new IllegalArgumentException("Planet id must contain only uppercase Latin letters and digits");
        }
    }

    private void validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Planet name cannot be null");
        }

        String trimmedName = name.trim();

        if (trimmedName.isEmpty() || trimmedName.length() > 500) {
            throw new IllegalArgumentException("Planet name length must be from 1 to 500 characters");
        }
    }

    private void rollback(Transaction transaction) {
        if (transaction != null && transaction.isActive()) {
            transaction.rollback();
        }
    }
}
