package org.example.BehaviouralDP.State;

public class RedLight implements TraficLightState {

    @Override
    public void changeLight(TrafficLight trafficLight) {
        System.out.println("Changing light from Red to Green");
        trafficLight.setCurrentState(new GreenLight());
    }

    @Override
    public String getColor() {
        return "Red";
    }
}
