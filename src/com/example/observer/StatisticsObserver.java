package com.example.observer;

public class StatisticsObserver implements Observer {

    private float minTemp = Float.MAX_VALUE;
    private float maxTemp = Float.MIN_VALUE;
    private float sumTemp = 0;
    private int count = 0;

    @Override
    public void update(float temperature, float humidity, float pressure) {
        if (temperature < minTemp) {
            minTemp = temperature;
        }
        if (temperature > maxTemp) {
            maxTemp = temperature;
        }
        sumTemp += temperature;
        count++;

        System.out.println("[Stats] min=" + minTemp +
                ", max=" + maxTemp +
                ", avg=" + (sumTemp / count));
    }
}
