package com.omer.evcharging.config;

import com.omer.evcharging.executor.ExecutorEngine;
import com.omer.evcharging.repository.SessionRepository;
import com.omer.evcharging.service.ChargingService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    // Fixed number of charging units (like worker threads)
    private static final int UNITS = 4;

    @Bean
    public SessionRepository sessionRepository() {
        return new SessionRepository();
    }

    @Bean
    public ExecutorEngine executionEngine() {
        return new ExecutorEngine(UNITS);
    }

    @Bean
    public ChargingService chargingService(SessionRepository repo, ExecutorEngine engine) {
        return new ChargingService(repo, engine);
    }
}
