package com.udacity.jdnd.course3.critter.user;
import com.udacity.jdnd.course3.critter.pet.Pet;
import jakarta.persistence.*;

import org.hibernate.annotations.Nationalized;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Customer extends Users {
    @Nationalized
    private String notes;

    @OneToMany(mappedBy = "customer")
    private List<Pet> pets = new ArrayList<>();

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
    public void addPet(Pet pet) {
        pets.add(pet);
    }
}
