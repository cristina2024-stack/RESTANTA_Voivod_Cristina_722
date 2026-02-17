package org.example.res_voivod_cristina_722.mODEL;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Astronaut {
    private int id;
    private String name;
    private String spacecraft;
    private AstronautStatus status;
    private int experienceLevel;
    public Astronaut(){}
    public Astronaut(int id, String name, String spacecraft, AstronautStatus status, int experienceLevel) {
        this.id = id;
        this.name = name;
        this.spacecraft = spacecraft;
        this.status = status;
        this.experienceLevel = experienceLevel;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpacecraft() {
        return spacecraft;
    }

    public AstronautStatus getStatus() {
        return status;
    }

    public int getExperienceLevel() {
        return experienceLevel;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpacecraft(String spacecraft) {
        this.spacecraft = spacecraft;
    }

    public void setStatus(AstronautStatus status) {
        this.status = status;
    }

    public void setExperienceLevel(int experienceLevel) {
        this.experienceLevel = experienceLevel;
    }
    public String toString(){return id + "|" + name + "|" + spacecraft + "|" + status + "|" + experienceLevel;}
}
