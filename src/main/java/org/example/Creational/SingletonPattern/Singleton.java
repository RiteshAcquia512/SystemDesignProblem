package org.example.Creational.SingletonPattern;

public class Singleton {
    public static void main(String[] args) {
        // Accessing the singleton instance
        AppSettings settings = AppSettings.getInstance();
        AppSettings settings2 = AppSettings.getInstance();

        if(settings==settings2) {
            System.out.println("Both settings instances are the same.");
        } else {
            System.out.println("Settings instances are different.");
        }

        // Displaying default settings
        System.out.println("Setting 1: " + settings.getSetting1());
        System.out.println("Setting 2: " + settings.getSetting2());

        // Modifying settings
        settings.setSetting1("Updated Setting 1");
        settings.setSetting2("Updated Setting 2");

        // Displaying updated settings
        System.out.println("Updated Setting 1: " + settings.getSetting1());
        System.out.println("Updated Setting 2: " + settings.getSetting2());
    }
}
