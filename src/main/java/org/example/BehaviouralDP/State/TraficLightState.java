package org.example.BehaviouralDP.State;

public interface TraficLightState {
    void changeLight(TrafficLight trafficLight);
    String getColor();
}
