package com.omer.evcharging.domain;

public class ChargingTask{
    private String name;
    private int durationSeconds;
    private int energyUnits;

    public ChargingTask(String name, int durationSeconds, int energyUnits) {
        this.name = name;
        this.durationSeconds = durationSeconds;
        this.energyUnits = energyUnits;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public int getEnergyUnits() {
        return energyUnits;
    }


}
