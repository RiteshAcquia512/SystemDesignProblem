package org.example.BehaviouralDP.ObserverPattern;

public class TabletDevice implements Observer {
    @Override
    public void update(float temperature) {
        System.out.println("Tablet Device: Temperature updated to " + temperature + " degrees.");
    }
}
