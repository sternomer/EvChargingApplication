package com.omer.evcharging.controller;

import com.omer.evcharging.domain.EVCHargingSession;
import com.omer.evcharging.dto.CreateSessionRequest;
import com.omer.evcharging.service.ChargingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sessions")

public class ChargingController {

    private ChargingService service;

    public ChargingController(ChargingService service) {
        this.service = service;
    }

    @PostMapping

    public EVCHargingSession create(@RequestBody CreateSessionRequest req){
        return service.createSession(req);
    }

    @GetMapping("/ready")

    public List<EVCHargingSession> getReady(){
        return service.getReadySessions();
    }


    @PostMapping("{id}/complete")

    public EVCHargingSession complete(@PathVariable String id){
        return service.completeSession(id);
    }



}
