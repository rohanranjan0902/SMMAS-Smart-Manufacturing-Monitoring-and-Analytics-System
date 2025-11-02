package com.smmas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "machines")
public class Machine {
    @Id
    private String id; // e.g., KILN-01
    private String name;
    private String location;
    private String type;

    public Machine() {}
    public Machine(String id, String name, String location, String type) {
        this.id = id; this.name = name; this.location = location; this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
