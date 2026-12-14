package com.mycompany.smarthomeproject;

public abstract class SmartDevice {
    private final String deviceName;
    private boolean isOn;
    private ActivityLog activityLog;
    private int turnOnCount;
    private int turnOffCount;
 
    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
        this.isOn = false;
        this.turnOnCount = 0;
        this.turnOffCount = 0;
    }

    public String getDeviceName() { return deviceName; }
    public boolean isOn() { return isOn; }
    public int getTurnOnCount() { return turnOnCount; }
    public int getTurnOffCount() { return turnOffCount; }
    public void setActivityLog(ActivityLog activityLog) { this.activityLog = activityLog; }

    protected void logActivity(String description) {
        if (activityLog != null) activityLog.addActivity(description);
    }

    public void turnOn() {
        if (!isOn) {
            isOn = true;
            turnOnCount++;
            logActivity(deviceName + " turned ON");
        }
    }

    public void turnOff() {
        if (isOn) {
            isOn = false;
            turnOffCount++;
            logActivity(deviceName + " turned OFF");
        }
    }

    public double getPowerConsumption() { return 0.0; }
    public abstract void displayStatus();
}
