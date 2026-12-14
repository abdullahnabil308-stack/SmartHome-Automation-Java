package com.mycompany.smarthomeproject;

import javax.swing.SwingUtilities;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        SmartHome home = new SmartHome();

        // Initialize Smart Devices
        home.addDevice(new Light("Living Room Light"));
        home.addDevice(new Light("Bedroom Light"));
        home.addDevice(new AirConditioner("Living Room AC"));
        home.addDevice(new SmartTV("Living Room TV"));
        home.addDevice(new SmartLock("Main Door"));

        // Start Smart Home Scheduler
        ScheduledExecutorService scheduleExecutor =
                Executors.newSingleThreadScheduledExecutor(r -> {
                    Thread thread = new Thread(r, "smart-home-scheduler");
                    thread.setDaemon(true);
                    return thread;
                });

        scheduleExecutor.scheduleAtFixedRate(
                home::checkSchedules,
                0,
                1,
                TimeUnit.SECONDS
        );

        // Launch GUI Dashboard
        SwingUtilities.invokeLater(() -> {

            Dashboard dashboard = new Dashboard(home);

            dashboard.setDefaultCloseOperation(
                    Dashboard.DO_NOTHING_ON_CLOSE
            );

            dashboard.addWindowListener(new WindowAdapter() {

                @Override
                public void windowClosing(WindowEvent e) {
                    scheduleExecutor.shutdown();
                    dashboard.dispose();
                }

            });

            dashboard.setVisible(true);
        });
    }
}