package com.mycompany.smarthomeproject;

public class SmartLock extends SmartDevice {
    private boolean locked = true;
    private SecurityAlert securityAlert;
    public SmartLock(String deviceName) { super(deviceName); }
    public boolean isLocked() { return locked; }
    public void setSecurityAlert(SecurityAlert securityAlert) { this.securityAlert = securityAlert; }

    public void unlockDoor() {
        if (locked) {
            locked = false;
            logActivity(getDeviceName() + " unlocked");
            if (securityAlert != null) securityAlert.addAlert(getDeviceName() + " was unlocked!", "HIGH");
            System.out.println(getDeviceName() + " unlocked.");
        } else System.out.println(getDeviceName() + " is already unlocked.");
    } 

    public void lockDoor() {
        if (!locked) {   
            locked = true;
            logActivity(getDeviceName() + " locked");
            System.out.println(getDeviceName() + " locked.");
        } else System.out.println(getDeviceName() + " is already locked.");
    }

    @Override public double getPowerConsumption() { return isOn() ? 5.0 : 0.0; }   // ternary operator instead of if-else
    @Override public void displayStatus() {
        System.out.println("Smart Lock: " + getDeviceName() + " | Door: " + (locked ? "LOCKED" : "UNLOCKED"));
    }
}
