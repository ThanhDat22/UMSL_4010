package com.packt.cardatabase.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Pet {

    //Data Fields
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String species;
    private LocalDate dob;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner")
    private Owner owner;

    // Constructors
    public Pet() {
    }
    public Pet(String name, String species, LocalDate dob, Owner owner) {
        super();
        this.name = name;
        this.species = species;
        this.dob = dob;
        this.owner = owner;
    }

    // Getters
    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Owner getOwner() {
        return owner;
    }

    // Setters

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}
