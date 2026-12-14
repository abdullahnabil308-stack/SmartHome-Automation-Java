package com.mycompany.smarthomeproject;

public class AirConditioner extends SmartDevice {
    public static final int MIN_TEMPERATURE = 16;
    public static final int MAX_TEMPERATURE = 30;
    private int temperature = 24;

    public AirConditioner(String deviceName) { super(deviceName); }
    public int getTemperature() { return temperature; }

    public void setTemperature(int temperature) {
        if (temperature < MIN_TEMPERATURE || temperature > MAX_TEMPERATURE) {
            System.out.println("Invalid temperature! Allowed range: 16 - 30 C");
            return;
        }
        if (this.temperature != temperature) {
            this.temperature = temperature;
            logActivity(getDeviceName() + " temperature set to " + temperature + " C");
        }
    }

    public void increaseTemperature() { setTemperature(temperature + 1); }
    public void decreaseTemperature() { setTemperature(temperature - 1); }

    public void automateTemperature(int currentRoomTemperature, int targetTemperature) {
        System.out.println("\n========== TEMPERATURE AUTOMATION ==========");
        System.out.println("Current Room Temperature: " + currentRoomTemperature + " C");
        System.out.println("Target Temperature: " + targetTemperature + " C");
        if (targetTemperature < MIN_TEMPERATURE || targetTemperature > MAX_TEMPERATURE) {
            System.out.println("Invalid target temperature! Allowed range: 16 - 30 C");
            return;
        }
        turnOn();
        setTemperature(targetTemperature);
        System.out.println("Temperature automation completed!");
        System.out.println("============================================");
    }

    @Override public double getPowerConsumption() { return isOn() ? 1500.0 : 0.0; }
    @Override public void displayStatus() {
        System.out.println("AC: " + getDeviceName() + " | Status: " + (isOn() ? "ON" : "OFF") + " | Temperature: " + temperature + " C");
    }
}
