package com.mycompany.smarthomeproject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class SecurityAlert {
    private static final Path FILE = Path.of("security_alerts.txt");
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final List<String> alerts = new ArrayList<>();

    public SecurityAlert() {
        if (Files.exists(FILE)) {
            try { alerts.addAll(Files.readAllLines(FILE)); }
            catch (IOException e) { System.out.println("Could not load security alerts: " + e.getMessage()); }
        }
    }

    public synchronized void addAlert(String message, String severity) {
        String entry = LocalDateTime.now().format(FORMAT) + " | " + severity.toUpperCase() + " | " + message;
        alerts.add(entry);
        try { Files.writeString(FILE, entry + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND); }
        catch (IOException e) { System.out.println("Could not save security alert: " + e.getMessage()); }
    }

    public synchronized int getAlertCount() { return alerts.size(); }
    public synchronized String getLatestAlert() { return alerts.isEmpty() ? "No alerts" : alerts.get(alerts.size() - 1); }

    public synchronized void displayAlerts() {
        System.out.println("\n========== SECURITY ALERTS ==========");
        if (alerts.isEmpty()) System.out.println("No security alerts recorded.");
        else alerts.forEach(System.out::println);
        System.out.println("=====================================");
    }
}
