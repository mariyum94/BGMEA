package com.example.bgmea.Shahtaz;

import java.io.Serializable;

public class ProductionManagerModelclass3 implements Serializable {

    private String id;
    private String name;
    private String skill;
    private String availability;

    public ProductionManagerModelclass3(String id, String name, String skill, String availability) {
        this.id = id;
        this.name = name;
        this.skill = skill;
        this.availability = availability;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSkill() {
        return skill;
    }

    public String getAvailability() {
        return availability;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    @Override
    public String toString() {
        return "ProductionManagerModelclass3{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", skill='" + skill + '\'' +
                ", availability='" + availability + '\'' +
                '}';
    }
}