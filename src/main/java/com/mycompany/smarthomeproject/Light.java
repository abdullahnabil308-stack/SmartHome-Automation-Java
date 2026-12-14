package com.mycompany.smarthomeproject;

public class Light extends SmartDevice {
    public Light(String deviceName) { super(deviceName); }
    @Override public double getPowerConsumption() { return isOn() ? 10.0 : 0.0; }
    @Override public void displayStatus() {
        System.out.println("Light: " + getDeviceName() + " | Status: " + (isOn() ? "ON" : "OFF"));
    }
}
