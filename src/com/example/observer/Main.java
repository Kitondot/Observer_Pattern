package com.example.observer;

public class Main {
    public static void main(String[] args) {

        WeatherStation weatherStation = new WeatherStation();


        Observer display1 = new DisplayObserver("Экран в офисе");
        Observer display2 = new DisplayObserver("Экран у входа");
        Observer alert = new AlertObserver(30.0f);
        Observer stats = new StatisticsObserver();


        weatherStation.addObserver(display1);
        weatherStation.addObserver(display2);
        weatherStation.addObserver(alert);
        weatherStation.addObserver(stats);


        weatherStation.setMeasurements(25.4f, 60.0f, 1013.0f);
        System.out.println("-----");
        weatherStation.setMeasurements(31.2f, 55.0f, 1011.0f);
        System.out.println("-----");
        weatherStation.setMeasurements(28.0f, 70.0f, 1009.0f);
    }
}
