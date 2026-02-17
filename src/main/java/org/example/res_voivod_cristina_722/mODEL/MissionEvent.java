package org.example.res_voivod_cristina_722.mODEL;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MissionEvent {
    private int id;
    private int astronautId;
    private int day;
    private MissionEventType type;
    private int basePoints;
   public MissionEvent(){}
    public MissionEvent(int id, int astronautId, int day, MissionEventType type, int basePoints) {
        this.id = id;
        this.astronautId = astronautId;
        this.day = day;
        this.type = type;
        this.basePoints = basePoints;
    }

    public int getId() {
        return id;
    }

    public int getAstronautId() {
        return astronautId;
    }

    public int getDay() {
        return day;
    }

    public MissionEventType getType() {
        return type;
    }

    public int getBasePoints() {
        return basePoints;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAstronautId(int astronautId) {
        this.astronautId = astronautId;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public void setType(MissionEventType type) {
        this.type = type;
    }

    public void setBasePoints(int basePoints) {
        this.basePoints = basePoints;
    }
}
