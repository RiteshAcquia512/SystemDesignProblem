package org.example.BehaviouralDP.State;

public class GreenLight implements TraficLightState {

    @Override
    public void changeLight(TrafficLight trafficLight) {
        System.out.println("Changing light from Green to Yellow");
        trafficLight.setCurrentState(new YellowLight());
    }

    @Override
    public String getColor() {
        return "Green";
    }

}
