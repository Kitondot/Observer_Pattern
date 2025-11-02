package com.example.observer;

public class AlertObserver implements Observer {

    private final float hotThreshold;

    public AlertObserver(float hotThreshold) {
        this.hotThreshold = hotThreshold;
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        if (temperature >= hotThreshold) {
            System.out.println("[ALERT] Слишком жарко! Температура = " + temperature);
        }
    }
}
