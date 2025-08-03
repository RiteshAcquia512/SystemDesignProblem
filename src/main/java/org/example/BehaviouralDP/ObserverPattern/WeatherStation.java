package org.example.BehaviouralDP.ObserverPattern;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation {

    List<Observer> observers;
    float temperature;

    WeatherStation() {
        this.observers = new ArrayList<>();
        this.temperature = 90.0f; // Default temperature
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyObservers(temperature);
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(float temperature) {
        for (Observer observer : observers) {
            observer.update(temperature);
        }
    }
}
