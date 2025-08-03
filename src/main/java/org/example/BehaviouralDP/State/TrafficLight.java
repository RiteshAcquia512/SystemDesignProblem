package org.example.BehaviouralDP.State;

public class TrafficLight {
    private TraficLightState currentState;

    public TrafficLight() {
        currentState = new RedLight(); // Initial state
    }

    public void setCurrentState(TraficLightState state) {
        this.currentState = state;
    }

    public void changeLight() {
        currentState.changeLight(this);
    }

    public String getCurrentColor() {
        return currentState.getColor();
    }

}
