package org.example.service;

import org.example.Database;
import org.example.model.Client;
import org.example.model.Planet;
import org.example.model.Ticket;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class TicketCrudService {
    public long create(long clientId, String fromPlanetId, String toPlanetId) {
        validateClientId(clientId);
        validatePlanetId(fromPlanetId, "fromPlanetId");
        validatePlanetId(toPlanetId, "toPlanetId");

        Session session = Database.getInstance().getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Client client = session.find(Client.class, clientId);
            Planet fromPlanet = session.find(Planet.class, fromPlanetId.trim());
            Planet toPlanet = session.find(Planet.class, toPlanetId.trim());

            validateExistingClient(client, clientId);
            validateExistingPlanet(fromPlanet, fromPlanetId);
            validateExistingPlanet(toPlanet, toPlanetId);

            Ticket ticket = new Ticket(client, fromPlanet, toPlanet);
            session.persist(ticket);

            transaction.commit();
            return ticket.getId();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        } finally {
            session.close();
        }
    }

    public Ticket getById(long id) {
        validateTicketId(id);

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            Ticket ticket = session.find(Ticket.class, id);

            if (ticket == null) {
                throw new RuntimeException("Ticket with id " + id + " was not found");
            }

            Hibernate.initialize(ticket.getClient());
            Hibernate.initialize(ticket.getFromPlanet());
            Hibernate.initialize(ticket.getToPlanet());

            return ticket;
        }
    }

    public void updateRoute(long id, String fromPlanetId, String toPlanetId) {
        validateTicketId(id);
        validatePlanetId(fromPlanetId, "fromPlanetId");
        validatePlanetId(toPlanetId, "toPlanetId");

        Session session = Database.getInstance().getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Ticket ticket = session.find(Ticket.class, id);
            Planet fromPlanet = session.find(Planet.class, fromPlanetId.trim());
            Planet toPlanet = session.find(Planet.class, toPlanetId.trim());

            if (ticket == null) {
                throw new RuntimeException("Ticket with id " + id + " was not found");
            }

            validateExistingPlanet(fromPlanet, fromPlanetId);
            validateExistingPlanet(toPlanet, toPlanetId);

            ticket.setFromPlanet(fromPlanet);
            ticket.setToPlanet(toPlanet);

            transaction.commit();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        } finally {
            session.close();
        }
    }

    public void deleteById(long id) {
        validateTicketId(id);

        Session session = Database.getInstance().getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Ticket ticket = session.find(Ticket.class, id);

            if (ticket == null) {
                throw new RuntimeException("Ticket with id " + id + " was not found");
            }

            session.remove(ticket);

            transaction.commit();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        } finally {
            session.close();
        }
    }

    public List<Ticket> listAll() {
        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            return session.createQuery("""
                    select t from Ticket t
                    join fetch t.client
                    join fetch t.fromPlanet
                    join fetch t.toPlanet
                    order by t.id
                    """, Ticket.class).list();
        }
    }

    private void validateClientId(long clientId) {
        if (clientId <= 0) {
            throw new IllegalArgumentException("Client id must be positive");
        }
    }

    private void validateTicketId(long ticketId) {
        if (ticketId <= 0) {
            throw new IllegalArgumentException("Ticket id must be positive");
        }
    }

    private void validatePlanetId(String planetId, String fieldName) {
        if (planetId == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }

        String trimmedId = planetId.trim();

        if (trimmedId.isEmpty() || !trimmedId.matches("^[A-Z0-9]+$")) {
            throw new IllegalArgumentException(fieldName + " must contain only uppercase Latin letters and digits");
        }
    }

    private void validateExistingClient(Client client, long clientId) {
        if (client == null) {
            throw new IllegalArgumentException("Cannot create ticket for non-existing client with id " + clientId);
        }
    }

    private void validateExistingPlanet(Planet planet, String planetId) {
        if (planet == null) {
            throw new IllegalArgumentException("Cannot create ticket for non-existing planet with id " + planetId);
        }
    }

    private void rollback(Transaction transaction) {
        try {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
        } catch (RuntimeException ignored) {
        }
    }
}
