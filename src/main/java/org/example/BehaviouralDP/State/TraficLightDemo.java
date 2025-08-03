package org.example.BehaviouralDP.State;

public class TraficLightDemo {
    public static void main(String[] args) {
        TrafficLight trafficLight = new TrafficLight();

        System.out.println("Initial light color: " + trafficLight.getCurrentColor());

        // Change to Green
        trafficLight.changeLight();
        System.out.println("Changed to light color: " + trafficLight.getCurrentColor());

        // Change to Yellow
        trafficLight.changeLight();
        System.out.println("Changed to light color: " + trafficLight.getCurrentColor());

        // Change to Red
        trafficLight.changeLight();
        System.out.println("Changed to light color: " + trafficLight.getCurrentColor());
    }
}
