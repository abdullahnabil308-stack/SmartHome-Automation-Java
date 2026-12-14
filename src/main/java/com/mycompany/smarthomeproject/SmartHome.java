package com.mycompany.smarthomeproject;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SmartHome {
    private final List<SmartDevice> devices = new ArrayList<>();
    private final List<DeviceSchedule> schedules = new ArrayList<>();
    private final ActivityLog activityLog = new ActivityLog();
    private final SecurityAlert securityAlert = new SecurityAlert();

    public void addDevice(SmartDevice device) {
        device.setActivityLog(activityLog);
        if (device instanceof SmartLock lock) lock.setSecurityAlert(securityAlert);
        devices.add(device);
        activityLog.addActivity("Device added: " + device.getDeviceName());
    }

    public List<SmartDevice> getDevices() { return Collections.unmodifiableList(devices); }
    public SmartDevice getDeviceByName(String name) {
        for (SmartDevice device : devices) if (device.getDeviceName().equalsIgnoreCase(name)) return device;
        return null;
    }
    public SmartLock getMainDoor() {
        for (SmartDevice device : devices) if (device instanceof SmartLock lock) return lock;
        return null;
    }
    public ActivityLog getActivityLog() { return activityLog; }
    public SecurityAlert getSecurityAlert() { return securityAlert; }

    public void displayAllDevices() {
        System.out.println("\n========== ALL SMART DEVICES ==========");
        for (SmartDevice device : devices) device.displayStatus();
        System.out.println("========================================");
    }

    public void activateNightMode() {
        System.out.println("\nActivating Night Mode...");
        for (SmartDevice device : devices) {
            if (device instanceof Light || device instanceof SmartTV) device.turnOff();
            else if (device instanceof AirConditioner ac) { ac.turnOn(); ac.setTemperature(24); }
            else if (device instanceof SmartLock lock) lock.lockDoor();
        }
        activityLog.addActivity("Night Mode activated");
    }

    public void activateAwayMode() {
        System.out.println("\nActivating Away Mode...");
        for (SmartDevice device : devices) {
            if (device instanceof SmartLock lock) lock.lockDoor();
            else device.turnOff();
        }
        activityLog.addActivity("Away Mode activated");
    }

    public synchronized void addSchedule(SmartDevice device, boolean turnOn, LocalTime time) {
        schedules.add(new DeviceSchedule(device, turnOn, time));
        activityLog.addActivity("Schedule added for " + device.getDeviceName() + " at " + time + " action=" + (turnOn ? "ON" : "OFF"));
        System.out.println("Schedule added successfully.");
    }

    public synchronized void displaySchedules() {
        System.out.println("\n========== DEVICE SCHEDULES ==========");
        if (schedules.isEmpty()) System.out.println("No schedules added yet.");
        else schedules.forEach(DeviceSchedule::displaySchedule);
        System.out.println("======================================");
    }

    public synchronized void checkSchedules() {
        LocalTime now = LocalTime.now().withSecond(0).withNano(0);
        for (DeviceSchedule schedule : schedules) {
            if (!schedule.isExecuted() && !now.isBefore(schedule.getScheduledTime())) {
                if (schedule.isTurnOn()) schedule.getDevice().turnOn(); else schedule.getDevice().turnOff();
                schedule.setExecuted(true);
                activityLog.addActivity("Schedule executed for " + schedule.getDevice().getDeviceName());
                System.out.println("\n" + schedule.getDevice().getDeviceName() + " turned " + (schedule.isTurnOn() ? "ON" : "OFF") + " by schedule.");
            }
        }
    }

    public void displayEnergyReport() {
        double total = 0;
        System.out.println("\n========== ENERGY REPORT ==========");
        for (SmartDevice device : devices) {
            double watts = device.getPowerConsumption();
            total += watts;
            System.out.printf("%-22s %.1f W%n", device.getDeviceName(), watts);
        }
        System.out.printf("Total Power: %.1f W%n", total);
        System.out.printf("Estimated hourly energy: %.3f kWh%n", total / 1000.0);
        System.out.println("Note: These are illustrative estimates, not real meter readings.");
        System.out.println("===================================");
    }

    public void displayUsageStatistics() {
        System.out.println("\n========== DEVICE USAGE STATISTICS ==========");
        SmartDevice mostUsed = null;
        int highest = 0;
        for (SmartDevice device : devices) {
            int on = device.getTurnOnCount(), off = device.getTurnOffCount();
            System.out.println("\nDevice: " + device.getDeviceName());
            System.out.println("Turned ON: " + on + " times");
            System.out.println("Turned OFF: " + off + " times");
            System.out.println("Total Operations: " + (on + off));
            if (on > highest) { highest = on; mostUsed = device; }
        }
        if (mostUsed != null) System.out.println("\nMost Activated Device: " + mostUsed.getDeviceName() + " (" + highest + " activations)");
        else System.out.println("\nNo device activation recorded yet.");
        System.out.println("=============================================");
    }

    public void displaySecurityDashboard() {
        SmartLock door = getMainDoor();
        System.out.println("\n========== SECURITY DASHBOARD ==========");
        System.out.println("Total devices: " + devices.size());
        System.out.println("Total alerts: " + securityAlert.getAlertCount());
        System.out.println("Main door: " + (door == null ? "NOT CONFIGURED" : door.isLocked() ? "LOCKED" : "UNLOCKED"));
        System.out.println("Latest alert: " + securityAlert.getLatestAlert());
        System.out.println("Security status: " + (door == null || door.isLocked() ? "SECURE" : "WARNING"));
        System.out.println("========================================");
    }
}
