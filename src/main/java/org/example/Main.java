package org.example;

import org.example.service.ClientCrudService;
import org.example.service.PlanetCrudService;
import org.example.service.TicketCrudService;

public class Main {
    public static void main(String[] args) {
        ClientCrudService clientService = new ClientCrudService();
        PlanetCrudService planetService = new PlanetCrudService();
        TicketCrudService ticketService = new TicketCrudService();

        System.out.println("All clients:");
        System.out.println(clientService.listAll());

        System.out.println("All planets:");
        System.out.println(planetService.listAll());

        System.out.println("All tickets:");
        System.out.println(ticketService.listAll());

        long clientId = clientService.create("Test Client");
        createPlanetIfMissing(planetService, "PLUTO", "Pluto");

        long ticketId = ticketService.create(clientId, "EARTH", "PLUTO");
        System.out.println("Created ticket:");
        System.out.println(ticketService.getById(ticketId));

        clientService.setName(clientId, "Updated Test Client");
        planetService.setName("PLUTO", "Updated Pluto");
        ticketService.updateRoute(ticketId, "PLUTO", "MARS");

        System.out.println("Updated client:");
        System.out.println(clientService.getById(clientId));

        System.out.println("Updated planet:");
        System.out.println(planetService.getById("PLUTO"));

        System.out.println("Updated ticket:");
        System.out.println(ticketService.getById(ticketId));

        try {
            ticketService.create(999999, "EARTH", "MARS");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation works: " + e.getMessage());
        }

        try {
            ticketService.create(clientId, "EARTH", "UNKNOWN");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation works: " + e.getMessage());
        }

        ticketService.deleteById(ticketId);
        clientService.deleteById(clientId);

        System.out.println("CRUD test finished successfully");
    }

    private static void createPlanetIfMissing(PlanetCrudService planetService, String id, String name) {
        try {
            planetService.getById(id);
        } catch (RuntimeException e) {
            planetService.create(id, name);
        }
    }
}
