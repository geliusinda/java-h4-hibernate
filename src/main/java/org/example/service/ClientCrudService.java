package org.example.service;

import org.example.Database;
import org.example.model.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ClientCrudService {
    public long create(String name) {
        validateName(name);

        Transaction transaction = null;

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Client client = new Client(name.trim());
            session.persist(client);

            transaction.commit();
            return client.getId();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    public Client getById(long id) {
        validateId(id);

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            Client client = session.find(Client.class, id);

            if (client == null) {
                throw new RuntimeException("Client with id " + id + " was not found");
            }

            return client;
        }
    }

    public void setName(long id, String name) {
        validateId(id);
        validateName(name);

        Transaction transaction = null;

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Client client = session.find(Client.class, id);

            if (client == null) {
                throw new RuntimeException("Client with id " + id + " was not found");
            }

            client.setName(name.trim());

            transaction.commit();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    public void deleteById(long id) {
        validateId(id);

        Transaction transaction = null;

        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Client client = session.find(Client.class, id);

            if (client == null) {
                throw new RuntimeException("Client with id " + id + " was not found");
            }

            session.remove(client);

            transaction.commit();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    public List<Client> listAll() {
        try (Session session = Database.getInstance().getSessionFactory().openSession()) {
            return session.createQuery("from Client order by id", Client.class).list();
        }
    }

    private void validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Client name cannot be null");
        }

        String trimmedName = name.trim();

        if (trimmedName.length() < 3 || trimmedName.length() > 200) {
            throw new IllegalArgumentException("Client name length must be from 3 to 200 characters");
        }
    }

    private void validateId(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Client id must be positive");
        }
    }

    private void rollback(Transaction transaction) {
        if (transaction != null && transaction.isActive()) {
            transaction.rollback();
        }
    }
}
