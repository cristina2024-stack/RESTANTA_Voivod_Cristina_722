package org.example.res_voivod_cristina_722.mODEL;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Supply {
    private int id;
    private int astronautId;
    private SupplyType type;
    private int value;
    public Supply(){}
    public Supply(int id, int astronautId, SupplyType type, int value) {
        this.id = id;
        this.astronautId = astronautId;
        this.type = type;
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public int getAstronautId() {
        return astronautId;
    }

    public SupplyType getType() {
        return type;
    }

    public int getValue() {
        return value;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAstronautId(int astronautId) {
        this.astronautId = astronautId;
    }

    public void setType(SupplyType type) {
        this.type = type;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
