package com.mycompany.smarthomeproject;

public class SmartTV extends SmartDevice {
    private int volume = 10;
    public SmartTV(String deviceName) { super(deviceName); }
    public int getVolume() { return volume; }
    public void setVolume(int volume) {
        if (volume < 0 || volume > 100) {
            System.out.println("Invalid volume! Allowed range: 0 - 100");
            return;
        }
        this.volume = volume;
        logActivity(getDeviceName() + " volume set to " + volume);
    }
    public void increaseVolume() { setVolume(Math.min(100, volume + 1)); }
    public void decreaseVolume() { setVolume(Math.max(0, volume - 1)); }
    @Override public double getPowerConsumption() { return isOn() ? 100.0 : 0.0; }
    @Override public void displayStatus() {
        System.out.println("TV: " + getDeviceName() + " | Status: " + (isOn() ? "ON" : "OFF") + " | Volume: " + volume);
    }
}
