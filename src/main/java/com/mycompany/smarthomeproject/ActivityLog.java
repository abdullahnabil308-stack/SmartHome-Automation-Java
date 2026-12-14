package com.mycompany.smarthomeproject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ActivityLog {
    private static final Path FILE = Path.of("activity_log.txt");
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final List<String> activities = new ArrayList<>();

    public ActivityLog() {
        if (Files.exists(FILE)) {
            try { activities.addAll(Files.readAllLines(FILE)); }
            catch (IOException e) { System.out.println("Could not load activity log: " + e.getMessage()); }
        }
    }

    public synchronized void addActivity(String description) {
        String entry = LocalDateTime.now().format(FORMAT) + " | " + description;
        activities.add(entry);
        try { Files.writeString(FILE, entry + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND); }
        catch (IOException e) { System.out.println("Could not save activity: " + e.getMessage()); }
    }

    public synchronized void displayActivities() {
        System.out.println("\n========== ACTIVITY LOG ==========");
        if (activities.isEmpty()) System.out.println("No activities recorded yet.");
        else activities.forEach(System.out::println);
        System.out.println("==================================");
    }
}
