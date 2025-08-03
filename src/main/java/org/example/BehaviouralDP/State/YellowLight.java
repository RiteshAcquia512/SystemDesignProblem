package org.example.BehaviouralDP.State;

public class YellowLight implements TraficLightState {

    @Override
    public void changeLight(TrafficLight trafficLight) {
        System.out.println("Changing light from Yellow to Red");
        trafficLight.setCurrentState(new RedLight());
    }

    @Override
    public String getColor() {
        return "Yellow";
    }
}
