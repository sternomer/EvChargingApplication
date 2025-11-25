package com.omer.evcharging.executor;

import com.omer.evcharging.domain.ChargingTask;
import com.omer.evcharging.domain.EVCHargingSession;

public class SessionWorker implements Runnable {

    private EVCHargingSession session;

    public SessionWorker(EVCHargingSession session) {
        this.session = session;
    }

    @Override
    public void run() {
        try {
            session.markInProgress();

            for(ChargingTask t : session.getChargingTasks()){
                Thread.sleep(t.getDurationSeconds() * 1000L);
            }
            session.markReady();
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

}
