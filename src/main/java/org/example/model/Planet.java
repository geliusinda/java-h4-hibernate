package org.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "planet")
public class Planet {
    @Id
    @Column(name = "id", nullable = false, length = 50)
    private String id;

    @Column(name = "name", nullable = false, length = 500)
    private String name;

    @OneToMany(mappedBy = "fromPlanet")
    private List<Ticket> ticketsFrom = new ArrayList<>();

    @OneToMany(mappedBy = "toPlanet")
    private List<Ticket> ticketsTo = new ArrayList<>();

    public Planet() {
    }

    public Planet(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Ticket> getTicketsFrom() {
        return ticketsFrom;
    }

    public void setTicketsFrom(List<Ticket> ticketsFrom) {
        this.ticketsFrom = ticketsFrom;
    }

    public List<Ticket> getTicketsTo() {
        return ticketsTo;
    }

    public void setTicketsTo(List<Ticket> ticketsTo) {
        this.ticketsTo = ticketsTo;
    }

    @Override
    public String toString() {
        return "Planet{id='" + id + "', name='" + name + "'}";
    }
}
