package org.example.BehaviouralDP.ObserverPattern;

public class WeatherObsPattern {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        Observer mobileDevice = new MobileDevice();
        Observer tabletDevice = new TabletDevice();

        weatherStation.addObserver(mobileDevice);
        weatherStation.addObserver(tabletDevice);

        // Simulate temperature changes
        weatherStation.setTemperature(95.0f);
        weatherStation.setTemperature(85.0f);
        weatherStation.setTemperature(75.0f);
    }
}
