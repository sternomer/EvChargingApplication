package com.omer.evcharging.service;

import com.omer.evcharging.catalog.TaskCatalog;
import com.omer.evcharging.domain.ChargingTask;
import com.omer.evcharging.domain.EVCHargingSession;
import com.omer.evcharging.domain.SessionStatus;
import com.omer.evcharging.dto.CreateSessionRequest;

import com.omer.evcharging.executor.ExecutorEngine;
import com.omer.evcharging.repository.SessionRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class ChargingService {

    private SessionRepository repo;
    private ExecutorEngine engine;

    public ChargingService(SessionRepository repo, ExecutorEngine engine) {
        this.repo = repo;
        this.engine = engine;
    }

    public EVCHargingSession createSession(CreateSessionRequest req) {
        List<ChargingTask> tasks = req.tasks.stream().map(TaskCatalog::getTask).collect(Collectors.toList());

        EVCHargingSession session = new EVCHargingSession(
                UUID.randomUUID().toString(),
                req.vehicleId,
                req.stationPort,
                tasks

        );

        repo.save(session);
        engine.submit(session);
        return session;
    }
    public EVCHargingSession completeSession(String id) {
        System.out.println();
        EVCHargingSession session = repo.findById(id);

        if (session == null) {
            System.out.println("Session not found");
            throw new IllegalArgumentException("Session not found: " + id);
        }
        if(session.getStatus() != SessionStatus.READY) {
            System.out.println("Session is already in progress");
            throw new IllegalArgumentException("Session is not ready: " + id);
        }
        session.markCompleted();
        System.out.println("Session completed");
        repo.save(session);
        System.out.println("Session completed" + session.getSessionId());

        return session;

    }
    public List<EVCHargingSession> getReadySessions() {
        System.out.println("Getting ready sessions" + repo.findReady());
        return repo.findReady();
    }

}
