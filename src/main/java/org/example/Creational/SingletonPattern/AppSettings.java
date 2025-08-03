package org.example.Creational.SingletonPattern;

public class AppSettings {

    private static AppSettings instance;
    private String setting1;
    private String setting2;

    private AppSettings() {
        // Private constructor to prevent instantiation
        setting1 = "Default Setting 1";
        setting2 = "Default Setting 2";
    }

    public static AppSettings getInstance() {
        if (instance == null) {
            instance = new AppSettings();
        }
        return instance;
    }

    public String getSetting1() {
        return setting1;
    }

    public void setSetting1(String setting1) {
        this.setting1 = setting1;
    }

    public String getSetting2() {
        return setting2;
    }

    public void setSetting2(String setting2) {
        this.setting2 = setting2;
    }

}
