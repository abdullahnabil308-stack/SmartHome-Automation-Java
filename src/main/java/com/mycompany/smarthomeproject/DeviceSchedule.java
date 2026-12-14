package com.mycompany.smarthomeproject;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DeviceSchedule {
    private final SmartDevice device;
    private final boolean turnOn;
    private final LocalTime scheduledTime;
    private boolean executed;

    public DeviceSchedule(SmartDevice device, boolean turnOn, LocalTime scheduledTime) {
        this.device = device;
        this.turnOn = turnOn;
        this.scheduledTime = scheduledTime;
        this.executed = false;
    }
    public SmartDevice getDevice() { return device; }
    public boolean isTurnOn() { return turnOn; }
    public LocalTime getScheduledTime() { return scheduledTime; }
    public boolean isExecuted() { return executed; }
    public void setExecuted(boolean executed) { this.executed = executed; }

    public void displaySchedule() {
        System.out.println(device.getDeviceName() + " | " + (turnOn ? "TURN ON" : "TURN OFF") + " | "
                + scheduledTime.format(DateTimeFormatter.ofPattern("HH:mm")) + " | " + (executed ? "EXECUTED" : "PENDING"));
    }
}
