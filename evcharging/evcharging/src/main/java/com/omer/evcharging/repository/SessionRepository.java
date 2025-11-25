package com.omer.evcharging.repository;

import com.omer.evcharging.domain.EVCHargingSession;


import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SessionRepository {

    private final Map<String, EVCHargingSession> storage = new ConcurrentHashMap<>();

    public void save(EVCHargingSession session) {
        storage.put(session.getSessionId(), session);
    }

    public EVCHargingSession findById(String id) {
        return storage.get(id);
    }

    public List<EVCHargingSession> findReady() {
        List<EVCHargingSession> list = new ArrayList<>();
        for (EVCHargingSession s : storage.values()) {
            if (s.getStatus().name().equals("READY")) {
                list.add(s);
            }
        }
        return list;
    }
}
