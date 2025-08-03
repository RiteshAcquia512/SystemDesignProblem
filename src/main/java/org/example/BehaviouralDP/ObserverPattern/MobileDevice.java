package org.example.BehaviouralDP.ObserverPattern;

public class MobileDevice implements Observer{
    @Override
    public void update(float temperature) {
        System.out.println("Mobile Device: Temperature updated to " + temperature + " degrees.");
    }
}
