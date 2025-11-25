package com.omer.evcharging.domain;

import java.time.Instant;
import java.util.List;

public class EVCHargingSession {
    private String sessionId;
    private String vehicleId;
    private String StationPort;
    private List<ChargingTask> chargingTasks;

    private SessionStatus status;
    private int totalDurationSeconds;
    private int totalEnergyUnits;
    private Instant createdAt;
    private Instant readyAt;


    public EVCHargingSession(String sessionId,String vehicleId,String StationPort,List<ChargingTask> chargingTasks) {
        this.sessionId = sessionId;
        this.vehicleId = vehicleId;
        this.StationPort = StationPort;
        this.chargingTasks = chargingTasks;
        this.status = SessionStatus.NEW;

        this.totalDurationSeconds = chargingTasks.stream().mapToInt(ChargingTask::getDurationSeconds).sum();
        this.totalEnergyUnits = chargingTasks.stream().mapToInt(ChargingTask::getEnergyUnits).sum();

        this.createdAt = Instant.now();
        this.readyAt = null;
    }

    public String getSessionId() {
        return sessionId;
    }
    public String getVehicleId() {
        return vehicleId;
    }

    public String getStationPort() {
        return StationPort;
    }

    public List<ChargingTask> getChargingTasks() {
        return chargingTasks;
    }

    public SessionStatus getStatus() {
        return status;
    }

    public int getTotalDurationSeconds() {
        return totalDurationSeconds;
    }

    public int getTotalEnergyUnits() {
        return totalEnergyUnits;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getReadyAt() {
        return readyAt;
    }

    public void markInProgress() {
        this.status = SessionStatus.IN_PROGRESS;
    }

    public void markReady() {
        this.status = SessionStatus.READY;
    }

    public void markCompleted() {
        this.status = SessionStatus.COMPLETED;
    }

}
