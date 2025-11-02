package com.example.observer;

public class DisplayObserver implements Observer {

    private final String name;

    public DisplayObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("[" + name + "] Текущая погода: " +
                "t=" + temperature + "°C, " +
                "h=" + humidity + "%, " +
                "p=" + pressure + " hPa");
    }
}
