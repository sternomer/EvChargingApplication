package com.omer.evcharging.catalog;

import com.omer.evcharging.domain.ChargingTask;

import java.util.Map;

public class TaskCatalog {

    private static Map<String, ChargingTask> tasks = Map.of(
            "Battery Diagnostics",new ChargingTask("Battery Diagnostics",20,5),
            "Fast Charge", new ChargingTask("Fast Charge", 40, 20),
            "Thermal Stabilization", new ChargingTask("Thermal Stabilization", 15, 3),
            "Energy Cell Calibration", new ChargingTask("Energy Cell Calibration", 25, 6)
    );

    public static ChargingTask getTask(String taskName){
        ChargingTask task = tasks.get(taskName);
        if(task == null){
            throw new IllegalArgumentException("Task " + taskName + " not found");

        }return task;
    }
}
