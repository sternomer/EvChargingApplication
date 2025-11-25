package com.omer.evcharging.executor;

import com.omer.evcharging.domain.EVCHargingSession;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorEngine {

    private final ExecutorService pool;

    // Constructor – must match the class name!
    public ExecutorEngine(int units) {
        this.pool = Executors.newFixedThreadPool(units);
    }

    public void submit(EVCHargingSession session) {
        pool.submit(new SessionWorker(session));
    }
}
