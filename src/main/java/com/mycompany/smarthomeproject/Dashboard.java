package com.mycompany.smarthomeproject;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

/**
 * Advanced Smart Home Dashboard.
 * Compatible with the existing SmartHome, SmartDevice, Light,
 * AirConditioner, SmartTV and SmartLock classes.
 */
public class Dashboard extends JFrame {

    private final SmartHome home;

    private static final Color BG = new Color(10, 15, 29);
    private static final Color SIDEBAR = new Color(13, 21, 39);
    private static final Color PANEL = new Color(22, 33, 55);
    private static final Color PANEL_2 = new Color(28, 42, 68);
    private static final Color BLUE = new Color(59, 130, 246);
    private static final Color GREEN = new Color(34, 197, 94);
    private static final Color RED = new Color(239, 68, 68);
    private static final Color ORANGE = new Color(245, 158, 11);
    private static final Color WHITE = new Color(241, 245, 249);
    private static final Color MUTED = new Color(148, 163, 184);

    private final CardLayout pageLayout = new CardLayout();
    private final JPanel pageContainer = new JPanel(pageLayout);
    private final JLabel clockLabel = new JLabel();
    private final JLabel connectionLabel = new JLabel("● SYSTEM ONLINE");
    private final JLabel pageTitleLabel = new JLabel("Overview");
    private final List<String> dashboardEvents = new ArrayList<>();

    private String currentPage = "Overview";
    private Timer uiTimer;
    private HomeSimulator simulator;

    public Dashboard(SmartHome home) {
        this.home = home;

        setTitle("Smart Home Automation System | Control Center");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1450, 900);
        setMinimumSize(new Dimension(1120, 720));
        setLocationRelativeTo(null);

        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createMainArea(), BorderLayout.CENTER);

        navigateTo("Overview");
        startLiveRefresh();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (uiTimer != null) {
                    uiTimer.stop();
                }
            }
        });
    }

    // ---------------------------------------------------------
    // MAIN LAYOUT
    // ---------------------------------------------------------

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 14, 20, 14));

        JLabel logo = new JLabel("SMART HOME");
        logo.setForeground(WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 23));
        logo.setBorder(new EmptyBorder(5, 10, 3, 0));

        JLabel subLogo = new JLabel("AUTOMATION CONTROL CENTER");
        subLogo.setForeground(MUTED);
        subLogo.setFont(new Font("Arial", Font.PLAIN, 9));
        subLogo.setBorder(new EmptyBorder(0, 10, 28, 0));

        sidebar.add(logo);
        sidebar.add(subLogo);

        addNav(sidebar, "Overview", "⌂");
        addNav(sidebar, "3D Simulator", "◇");
        addNav(sidebar, "All Devices", "▦");
        addNav(sidebar, "AC Control", "❄");
        addNav(sidebar, "TV Control", "▣");
        addNav(sidebar, "Smart Lock", "▤");
        addNav(sidebar, "Automation", "⚙");
        addNav(sidebar, "Schedules", "◷");

        addSection(sidebar, "ANALYTICS & SECURITY");
        addNav(sidebar, "Energy Monitor", "ϟ");
        addNav(sidebar, "Security Center", "⬡");
        addNav(sidebar, "Activity Feed", "≡");
        addNav(sidebar, "Usage Statistics", "▥");

        sidebar.add(Box.createVerticalGlue());

        JLabel version = new JLabel("SMART HOME  |  JAVA EDITION");
        version.setForeground(MUTED);
        version.setFont(new Font("Arial", Font.PLAIN, 9));
        version.setBorder(new EmptyBorder(12, 8, 5, 0));
        sidebar.add(version);

        return sidebar;
    }

    private void addSection(JPanel parent, String text) {
        JLabel label = new JLabel(text);
        label.setForeground(MUTED);
        label.setFont(new Font("Arial", Font.BOLD, 9));
        label.setBorder(new EmptyBorder(20, 10, 9, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        parent.add(label);
    }

    private void addNav(JPanel parent, String page, String symbol) {
        JButton button = new JButton(symbol + "    " + page);
        button.setMaximumSize(new Dimension(220, 42));
        button.setPreferredSize(new Dimension(220, 42));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setForeground(WHITE);
        button.setBackground(SIDEBAR);
        button.setFont(new Font("Arial", Font.PLAIN, 13));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 13, 10, 8));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> navigateTo(page));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(PANEL_2);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(SIDEBAR);
            }
        });

        parent.add(button);
        parent.add(Box.createVerticalStrut(3));
    }

    private JPanel createMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setBackground(SIDEBAR);
        topbar.setBorder(new EmptyBorder(15, 25, 15, 25));

        pageTitleLabel.setForeground(WHITE);
        pageTitleLabel.setFont(new Font("Arial", Font.BOLD, 19));

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 18, 0));
        topRight.setOpaque(false);

        connectionLabel.setForeground(GREEN);
        connectionLabel.setFont(new Font("Arial", Font.BOLD, 11));

        clockLabel.setForeground(MUTED);
        clockLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        topRight.add(connectionLabel);
        topRight.add(clockLabel);

        topbar.add(pageTitleLabel, BorderLayout.WEST);
        topbar.add(topRight, BorderLayout.EAST);

        pageContainer.setBackground(BG);

        main.add(topbar, BorderLayout.NORTH);
        main.add(pageContainer, BorderLayout.CENTER);
        return main;
    }

    private void navigateTo(String page) {
        currentPage = page;
        pageTitleLabel.setText(page);
        pageContainer.removeAll();

        JPanel view;
        switch (page) {
            case "3D Simulator" -> view = buildSimulatorPage();
            case "All Devices" -> view = buildDevicesPage();
            case "AC Control" -> view = buildACPage();
            case "TV Control" -> view = buildTVPage();
            case "Smart Lock" -> view = buildLockPage();
            case "Automation" -> view = buildAutomationPage();
            case "Schedules" -> view = buildSchedulesPage();
            case "Energy Monitor" -> view = buildEnergyPage();
            case "Security Center" -> view = buildSecurityPage();
            case "Activity Feed" -> view = buildActivityPage();
            case "Usage Statistics" -> view = buildStatisticsPage();
            default -> {
                currentPage = "Overview";
                pageTitleLabel.setText("Overview");
                view = buildOverviewPage();
            }
        }

        pageContainer.add(view, currentPage);
        pageLayout.show(pageContainer, currentPage);
        pageContainer.revalidate();
        pageContainer.repaint();
    }

    private JPanel createPage(String title, String subtitle) {
        JPanel page = new JPanel();
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(25, 28, 25, 28));
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel(title);
        heading.setForeground(WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(subtitle);
        description.setForeground(MUTED);
        description.setFont(new Font("Arial", Font.PLAIN, 13));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        page.add(heading);
        page.add(Box.createVerticalStrut(6));
        page.add(description);
        page.add(Box.createVerticalStrut(22));
        return page;
    }

    private JPanel createCard(String title) {
        JPanel card = new JPanel();
        card.setBackground(PANEL);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(47, 63, 91), 1, true),
                new EmptyBorder(18, 20, 18, 20)
        ));

        JLabel label = new JLabel(title);
        label.setForeground(WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(label);
        card.add(Box.createVerticalStrut(13));
        return card;
    }

    private JLabel label(String text, int size, Color color) {
        JLabel result = new JLabel(text);
        result.setForeground(color);
        result.setFont(new Font("Arial", Font.PLAIN, size));
        result.setAlignmentX(Component.LEFT_ALIGNMENT);
        return result;
    }

    private JButton actionButton(String text, Color color, Runnable action) {
        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 15, 10, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> {
            action.run();
            addEvent(text + " executed");
            navigateTo(currentPage);
        });
        return button;
    }

    private JPanel scroll(JComponent component) {
        JScrollPane pane = new JScrollPane(component);
        pane.setBorder(null);
        pane.getViewport().setBackground(BG);
        pane.setBackground(BG);
        pane.getVerticalScrollBar().setUnitIncrement(18);

        // Wrap JScrollPane in JPanel to match the page methods' return type.
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BG);
        wrapper.add(pane, BorderLayout.CENTER);
        return wrapper;
    }

    private void addEvent(String event) {
        dashboardEvents.add(0, LocalTime.now().format(
                DateTimeFormatter.ofPattern("HH:mm:ss")) + "  |  " + event);
        if (dashboardEvents.size() > 30) {
            dashboardEvents.remove(dashboardEvents.size() - 1);
        }
    }

    private void startLiveRefresh() {
        updateClock();
        uiTimer = new Timer(1000, e -> {
            updateClock();
            if ("Overview".equals(currentPage)
                    || "3D Simulator".equals(currentPage)
                    || "Energy Monitor".equals(currentPage)
                    || "Security Center".equals(currentPage)) {
                navigateTo(currentPage);
            }
        });
        uiTimer.start();
    }

    private void updateClock() {
        clockLabel.setText(LocalDateTime.now().format(
    DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy | hh:mm:ss a")
));
    }

    private List<SmartDevice> devices() {
        return home.getDevices();
    }

    private AirConditioner findAC() {
        for (SmartDevice device : devices()) {
            if (device instanceof AirConditioner ac) return ac;
        }
        return null;
    }

    private SmartTV findTV() {
        for (SmartDevice device : devices()) {
            if (device instanceof SmartTV tv) return tv;
        }
        return null;
    }

    private SmartLock findLock() {
        return home.getMainDoor();
    }

    // ---------------------------------------------------------
    // OVERVIEW
    // ---------------------------------------------------------

    private JPanel buildOverviewPage() {
        JPanel page = createPage(
                "Good day. Your home at a glance.",
                "Live status and quick controls for your smart home."
        );

        int active = 0;
        int locked = 0;
        double totalWatts = 0;

        for (SmartDevice device : devices()) {
            if (device.isOn()) active++;
            if (device instanceof SmartLock lock && lock.isLocked()) locked++;
            totalWatts += device.getPowerConsumption();
        }

        JPanel metrics = new JPanel(new GridLayout(1, 4, 14, 14));
        metrics.setBackground(BG);
        metrics.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));
        metrics.add(metricCard("TOTAL DEVICES", String.valueOf(devices().size()), BLUE));
        metrics.add(metricCard("ACTIVE DEVICES", String.valueOf(active), GREEN));
        metrics.add(metricCard("POWER LOAD", String.format("%.0f W", totalWatts), ORANGE));
        metrics.add(metricCard("SECURITY ALERTS",
                String.valueOf(home.getSecurityAlert().getAlertCount()), RED));

        page.add(metrics);
        page.add(Box.createVerticalStrut(20));

        JPanel content = new JPanel(new GridLayout(1, 2, 16, 16));
        content.setBackground(BG);
        content.setMaximumSize(new Dimension(Integer.MAX_VALUE, 330));

        JPanel quick = createCard("QUICK AUTOMATION");
        quick.add(label("Apply a complete home mode with one action.", 12, MUTED));
        quick.add(Box.createVerticalStrut(17));
        quick.add(actionButton("ACTIVATE NIGHT MODE", BLUE, home::activateNightMode));
        quick.add(Box.createVerticalStrut(10));
        quick.add(actionButton("ACTIVATE AWAY MODE", RED, home::activateAwayMode));
        quick.add(Box.createVerticalStrut(18));
        quick.add(label("Main door: " + (findLock() == null ? "Not configured"
                : findLock().isLocked() ? "LOCKED" : "UNLOCKED"), 13,
                findLock() == null || findLock().isLocked() ? GREEN : RED));

        JPanel summary = createCard("DEVICE SNAPSHOT");
        for (SmartDevice device : devices()) {
            String state;
            Color color;
            if (device instanceof SmartLock lock) {
                state = lock.isLocked() ? "LOCKED" : "UNLOCKED";
                color = lock.isLocked() ? GREEN : RED;
            } else {
                state = device.isOn() ? "ONLINE / ON" : "ONLINE / OFF";
                color = device.isOn() ? GREEN : MUTED;
            }
            summary.add(label(device.getDeviceName() + "   •   " + state, 12, color));
            summary.add(Box.createVerticalStrut(8));
        }

        content.add(quick);
        content.add(summary);
        page.add(content);
        page.add(Box.createVerticalStrut(20));

        JPanel lower = new JPanel(new GridLayout(1, 2, 16, 16));
        lower.setBackground(BG);
        lower.setMaximumSize(new Dimension(Integer.MAX_VALUE, 170));

        JPanel energy = createCard("ENERGY OVERVIEW");
        energy.add(label(String.format("Current estimated load: %.1f W", totalWatts),
                14, WHITE));
        energy.add(Box.createVerticalStrut(10));
        energy.add(label(String.format("Estimated hourly energy: %.3f kWh",
                totalWatts / 1000.0), 13, GREEN));

        JPanel alerts = createCard("LATEST SECURITY ALERT");
        alerts.add(label("Total alerts: " + home.getSecurityAlert().getAlertCount(),
                13, WHITE));
        alerts.add(Box.createVerticalStrut(8));
        alerts.add(label(String.valueOf(home.getSecurityAlert().getLatestAlert()),
                12, MUTED));

        lower.add(energy);
        lower.add(alerts);
        page.add(lower);

        return scroll(page);
    }

    private JPanel metricCard(String title, String value, Color accent) {
        JPanel card = createCard(title);
        JLabel number = label(value, 27, accent);
        number.setFont(new Font("Arial", Font.BOLD, 27));
        card.add(number);
        return card;
    }

    // ---------------------------------------------------------
    // DEVICE MANAGEMENT
    // ---------------------------------------------------------

    private JPanel buildDevicesPage() {
        JPanel page = createPage(
                "Device Management",
                "Control each connected device and inspect its current state."
        );

        JPanel grid = new JPanel(new GridLayout(0, 2, 15, 15));
        grid.setBackground(BG);

        for (SmartDevice device : devices()) {
            grid.add(buildDeviceCard(device));
        }

        page.add(grid);
        return scroll(page);
    }

    private JPanel buildDeviceCard(SmartDevice device) {
        JPanel card = createCard(device.getDeviceName());

        boolean state = device.isOn();
        String stateText = state ? "POWER ON" : "POWER OFF";
        if (device instanceof SmartLock lock) {
            state = lock.isLocked();
            stateText = state ? "DOOR LOCKED" : "DOOR UNLOCKED";
        }

        card.add(label("● " + stateText, 13, state ? GREEN : MUTED));
        card.add(Box.createVerticalStrut(8));

        if (device instanceof AirConditioner ac) {
            card.add(label("Temperature: " + ac.getTemperature() + " °C", 12, WHITE));
        } else if (device instanceof SmartTV tv) {
            card.add(label("Volume: " + tv.getVolume() + " / 100", 12, WHITE));
        } else if (device instanceof SmartLock lock) {
            card.add(label("Security state: " + (lock.isLocked() ? "Secure" : "Warning"),
                    12, lock.isLocked() ? GREEN : RED));
        } else {
            card.add(label("Estimated power: " + device.getPowerConsumption() + " W",
                    12, MUTED));
        }

        card.add(Box.createVerticalStrut(13));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 0));
        buttons.setBackground(PANEL);

        if (device instanceof SmartLock lock) {
            buttons.add(actionButton("LOCK", BLUE, lock::lockDoor));
            buttons.add(actionButton("UNLOCK", RED, lock::unlockDoor));
        } else {
            buttons.add(actionButton("TURN ON", GREEN, device::turnOn));
            buttons.add(actionButton("TURN OFF", RED, device::turnOff));
        }

        card.add(buttons);
        return card;
    }

    // ---------------------------------------------------------
    // AC CONTROL
    // ---------------------------------------------------------

    private JPanel buildACPage() {
        JPanel page = createPage(
                "Air Conditioner Control",
                "Adjust the target temperature and manage cooling power."
        );

        AirConditioner ac = findAC();
        if (ac == null) {
            page.add(label("No AirConditioner device was added to SmartHome.", 14, RED));
            return page;
        }

        JPanel card = createCard(ac.getDeviceName());
        card.add(label("Power status: " + (ac.isOn() ? "ON" : "OFF"), 15,
                ac.isOn() ? GREEN : MUTED));
        card.add(Box.createVerticalStrut(10));

        JLabel value = label("TARGET TEMPERATURE: " + ac.getTemperature() + " °C",
                20, WHITE);
        value.setFont(new Font("Arial", Font.BOLD, 20));

        JSlider slider = new JSlider(
                AirConditioner.MIN_TEMPERATURE,
                AirConditioner.MAX_TEMPERATURE,
                ac.getTemperature()
        );
        slider.setMajorTickSpacing(2);
        slider.setMinorTickSpacing(1);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setBackground(PANEL);
        slider.setForeground(WHITE);
        slider.addChangeListener(e ->
                value.setText("TARGET TEMPERATURE: " + slider.getValue() + " °C"));

        card.add(value);
        card.add(Box.createVerticalStrut(12));
        card.add(slider);
        card.add(Box.createVerticalStrut(15));
        card.add(actionButton("APPLY TEMPERATURE", BLUE,
                () -> ac.setTemperature(slider.getValue())));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setBackground(PANEL);
        buttons.add(actionButton("TURN ON", GREEN, ac::turnOn));
        buttons.add(actionButton("TURN OFF", RED, ac::turnOff));
        buttons.add(actionButton("+1 °C", PANEL_2, ac::increaseTemperature));
        buttons.add(actionButton("-1 °C", PANEL_2, ac::decreaseTemperature));

        card.add(Box.createVerticalStrut(15));
        card.add(buttons);

        page.add(card);
        return scroll(page);
    }

    // ---------------------------------------------------------
    // TV CONTROL
    // ---------------------------------------------------------

    private JPanel buildTVPage() {
        JPanel page = createPage(
                "Smart TV Control",
                "Manage television power and volume level."
        );

        SmartTV tv = findTV();
        if (tv == null) {
            page.add(label("No SmartTV device was added to SmartHome.", 14, RED));
            return page;
        }

        JPanel card = createCard(tv.getDeviceName());
        card.add(label("Power status: " + (tv.isOn() ? "ON" : "OFF"), 15,
                tv.isOn() ? GREEN : MUTED));

        JLabel volumeLabel = label("VOLUME: " + tv.getVolume(), 20, WHITE);
        volumeLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JSlider slider = new JSlider(0, 100, tv.getVolume());
        slider.setMajorTickSpacing(10);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setBackground(PANEL);
        slider.addChangeListener(e ->
                volumeLabel.setText("VOLUME: " + slider.getValue()));

        card.add(Box.createVerticalStrut(15));
        card.add(volumeLabel);
        card.add(slider);
        card.add(Box.createVerticalStrut(15));
        card.add(actionButton("APPLY VOLUME", BLUE,
                () -> tv.setVolume(slider.getValue())));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setBackground(PANEL);
        buttons.add(actionButton("TURN ON", GREEN, tv::turnOn));
        buttons.add(actionButton("TURN OFF", RED, tv::turnOff));
        buttons.add(actionButton("VOLUME +", PANEL_2, tv::increaseVolume));
        buttons.add(actionButton("VOLUME -", PANEL_2, tv::decreaseVolume));
        card.add(Box.createVerticalStrut(15));
        card.add(buttons);

        page.add(card);
        return scroll(page);
    }

    // ---------------------------------------------------------
    // SMART LOCK
    // ---------------------------------------------------------

    private JPanel buildLockPage() {
        JPanel page = createPage(
                "Smart Lock Security",
                "Monitor the main entrance and control the door lock."
        );

        SmartLock lock = findLock();
        if (lock == null) {
            page.add(label("No SmartLock device was added to SmartHome.", 14, RED));
            return page;
        }

        JPanel card = createCard("MAIN DOOR");
        JLabel state = label(lock.isLocked() ? "● DOOR LOCKED" : "● DOOR UNLOCKED",
                25, lock.isLocked() ? GREEN : RED);
        state.setFont(new Font("Arial", Font.BOLD, 25));

        card.add(state);
        card.add(Box.createVerticalStrut(18));
        card.add(actionButton("LOCK DOOR", BLUE, lock::lockDoor));
        card.add(Box.createVerticalStrut(10));
        card.add(actionButton("UNLOCK DOOR", RED, lock::unlockDoor));
        card.add(Box.createVerticalStrut(18));
        card.add(label("Unlocking the door creates a HIGH security alert.", 12, MUTED));

        page.add(card);
        return page;
    }

    // ---------------------------------------------------------
    // AUTOMATION
    // ---------------------------------------------------------

    private JPanel buildAutomationPage() {
        JPanel page = createPage(
                "Automation Center",
                "Run predefined routines for common home situations."
        );

        JPanel modes = new JPanel(new GridLayout(1, 2, 16, 16));
        modes.setBackground(BG);
        modes.setMaximumSize(new Dimension(Integer.MAX_VALUE, 230));

        JPanel night = createCard("NIGHT MODE");
        night.add(label("Prepare your home for nighttime.", 13, MUTED));
        night.add(Box.createVerticalStrut(15));
        night.add(label("• Turn off lights and TV", 12, WHITE));
        night.add(label("• Turn on AC and set it to 24 °C", 12, WHITE));
        night.add(label("• Lock the main door", 12, WHITE));
        night.add(Box.createVerticalStrut(15));
        night.add(actionButton("ACTIVATE NIGHT MODE", BLUE, home::activateNightMode));

        JPanel away = createCard("AWAY MODE");
        away.add(label("Secure your home while you are away.", 13, MUTED));
        away.add(Box.createVerticalStrut(15));
        away.add(label("• Turn off all devices except lock", 12, WHITE));
        away.add(label("• Lock the main door", 12, WHITE));
        away.add(Box.createVerticalStrut(15));
        away.add(actionButton("ACTIVATE AWAY MODE", RED, home::activateAwayMode));

        modes.add(night);
        modes.add(away);
        page.add(modes);
        return page;
    }

    // ---------------------------------------------------------
    // SCHEDULES
    // ---------------------------------------------------------

    private JPanel buildSchedulesPage() {
        JPanel page = createPage(
                "Device Scheduling",
                "Create a one-time daily clock schedule for a selected device."
        );

        JPanel form = createCard("CREATE NEW SCHEDULE");

        JComboBox<String> deviceBox = new JComboBox<>();
        for (SmartDevice device : devices()) {
            deviceBox.addItem(device.getDeviceName());
        }

        JComboBox<String> actionBox = new JComboBox<>(new String[]{"TURN ON", "TURN OFF"});
        JTextField timeField = new JTextField("20:30", 8);

        form.add(label("Select device", 12, MUTED));
        form.add(deviceBox);
        form.add(Box.createVerticalStrut(8));
        form.add(label("Required action", 12, MUTED));
        form.add(actionBox);
        form.add(Box.createVerticalStrut(8));
        form.add(label("Time (24-hour format HH:mm)", 12, MUTED));
        form.add(timeField);
        form.add(Box.createVerticalStrut(12));

        form.add(actionButton("ADD SCHEDULE", BLUE, () -> {
            try {
                String selectedName = (String) deviceBox.getSelectedItem();
                SmartDevice selectedDevice = home.getDeviceByName(selectedName);
                LocalTime time = LocalTime.parse(timeField.getText().trim());

                if (selectedDevice == null) {
                    JOptionPane.showMessageDialog(this, "Please select a valid device.");
                    return;
                }

                boolean turnOn = "TURN ON".equals(actionBox.getSelectedItem());
                home.addSchedule(selectedDevice, turnOn, time);
                addEvent("Schedule added: " + selectedName + " at " + time);
                JOptionPane.showMessageDialog(this, "Schedule added successfully.");
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid time. Use 24-hour format, for example 20:30.");
            }
        }));

        JPanel info = createCard("SCHEDULE INFORMATION");
        info.add(label("• Schedules are checked by the Main scheduler every second.", 12, WHITE));
        info.add(label("• Each schedule is executed once.", 12, WHITE));
        info.add(label("• The current implementation stores time, not a calendar date.", 12, WHITE));
        info.add(label("• Existing schedules are managed by SmartHome.", 12, WHITE));

        page.add(form);
        page.add(Box.createVerticalStrut(16));
        page.add(info);
        return scroll(page);
    }

    // ---------------------------------------------------------
    // ENERGY MONITOR
    // ---------------------------------------------------------

    private JPanel buildEnergyPage() {
        JPanel page = createPage(
                "Energy Monitoring",
                "Estimated power consumption based on each device's current state."
        );

        JPanel card = createCard("LIVE POWER CONSUMPTION");
        double total = 0;

        for (SmartDevice device : devices()) {
            double watts = device.getPowerConsumption();
            total += watts;

            JPanel row = new JPanel(new BorderLayout(10, 5));
            row.setBackground(PANEL);
            row.add(label(device.getDeviceName(), 13, WHITE), BorderLayout.WEST);
            row.add(label(String.format("%.1f W", watts), 13,
                    watts > 0 ? GREEN : MUTED), BorderLayout.EAST);
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
            card.add(row);
            card.add(Box.createVerticalStrut(9));
        }

        card.add(new JSeparator());
        card.add(Box.createVerticalStrut(15));

        JLabel totalLabel = label(String.format("TOTAL LOAD: %.1f W", total), 23, GREEN);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 23));
        card.add(totalLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(label(String.format("Estimated hourly energy: %.3f kWh", total / 1000.0),
                14, WHITE));
        card.add(Box.createVerticalStrut(8));
        card.add(label("These are illustrative estimates, not real meter readings.",
                11, MUTED));

        page.add(card);
        return scroll(page);
    }

    // ---------------------------------------------------------
    // SECURITY CENTER
    // ---------------------------------------------------------

    private JPanel buildSecurityPage() {
        JPanel page = createPage(
                "Security Center",
                "Review the current door state and security alert summary."
        );

        SmartLock lock = findLock();
        JPanel status = createCard("HOME SECURITY STATUS");

        status.add(label("Security alerts recorded: "
                + home.getSecurityAlert().getAlertCount(), 16, WHITE));
        status.add(Box.createVerticalStrut(12));

        String doorState = lock == null ? "NOT CONFIGURED"
                : lock.isLocked() ? "LOCKED — SECURE" : "UNLOCKED — CHECK DOOR";
        status.add(label("Main door: " + doorState, 15,
                lock == null || lock.isLocked() ? GREEN : RED));

        status.add(Box.createVerticalStrut(12));
        status.add(label("Latest alert:", 12, MUTED));
        status.add(label(String.valueOf(home.getSecurityAlert().getLatestAlert()),
                13, WHITE));

        if (lock != null) {
            status.add(Box.createVerticalStrut(16));
            status.add(actionButton("LOCK MAIN DOOR", BLUE, lock::lockDoor));
            status.add(Box.createVerticalStrut(8));
            status.add(actionButton("UNLOCK MAIN DOOR", RED, lock::unlockDoor));
        }

        page.add(status);
        return page;
    }

    // ---------------------------------------------------------
    // ACTIVITY FEED
    // ---------------------------------------------------------

    private JPanel buildActivityPage() {
        JPanel page = createPage(
                "Activity Feed",
                "Recent actions performed from this dashboard during the current session."
        );

        JPanel feed = createCard("RECENT DASHBOARD EVENTS");

        if (dashboardEvents.isEmpty()) {
            feed.add(label("No dashboard actions recorded in this session yet.", 13, MUTED));
        } else {
            for (String event : dashboardEvents) {
                feed.add(label("• " + event, 12, WHITE));
                feed.add(Box.createVerticalStrut(10));
            }
        }

        page.add(feed);
        return scroll(page);
    }

    // ---------------------------------------------------------
    // USAGE STATISTICS
    // ---------------------------------------------------------

    private JPanel buildStatisticsPage() {
        JPanel page = createPage(
                "Device Usage Statistics",
                "Activation counters collected by each SmartDevice object."
        );

        JPanel stats = createCard("DEVICE OPERATION COUNTERS");
        SmartDevice mostActivated = null;
        int highest = 0;

        for (SmartDevice device : devices()) {
            int on = device.getTurnOnCount();
            int off = device.getTurnOffCount();

            stats.add(label(device.getDeviceName(), 14, WHITE));
            stats.add(label("Turned ON: " + on + "     |     Turned OFF: " + off,
                    12, MUTED));
            stats.add(label("Total operations: " + (on + off), 12, BLUE));
            stats.add(Box.createVerticalStrut(13));

            if (on > highest) {
                highest = on;
                mostActivated = device;
            }
        }

        stats.add(new JSeparator());
        stats.add(Box.createVerticalStrut(12));
        stats.add(label("Most activated by ON count: "
                + (mostActivated == null ? "No activation recorded"
                : mostActivated.getDeviceName() + " (" + highest + ")"),
                14, GREEN));

        page.add(stats);
        return scroll(page);
    }

    // ---------------------------------------------------------
    // ANIMATED SMART HOME SIMULATOR
    // ---------------------------------------------------------

    private JPanel buildSimulatorPage() {
        JPanel page = createPage(
                "Smart Home Simulator",
                "Animated floor-plan visualization linked to the actual device states."
        );

        simulator = new HomeSimulator();
        simulator.setPreferredSize(new Dimension(900, 560));
        simulator.setMinimumSize(new Dimension(700, 480));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(PANEL);
        wrapper.setBorder(new LineBorder(new Color(47, 63, 91), 1, true));
        wrapper.add(simulator, BorderLayout.CENTER);
        page.add(wrapper);

        JPanel legend = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 10));
        legend.setBackground(BG);
        legend.add(label("● Green = Active", 11, GREEN));
        legend.add(label("● Grey = Inactive", 11, MUTED));
        legend.add(label("● Red = Unlocked door", 11, RED));
        page.add(legend);

        return page;
    }

    private class HomeSimulator extends JPanel {
        private float pulse = 0f;
        private boolean rising = true;
        private final Timer animationTimer;

        HomeSimulator() {
            setBackground(new Color(14, 23, 41));
            animationTimer = new Timer(45, e -> {
                if (rising) {
                    pulse += 0.035f;
                    if (pulse >= 1f) rising = false;
                } else {
                    pulse -= 0.035f;
                    if (pulse <= 0f) rising = true;
                }
                repaint();
            });
            animationTimer.start();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g.setColor(new Color(18, 30, 51));
            g.fillRoundRect(25, 25, w - 50, h - 50, 28, 28);

            int left = Math.max(65, w / 8);
            int top = 105;
            int houseW = w - 2 * left;
            int houseH = h - 190;
            int midX = left + houseW / 2;
            int midY = top + houseH / 2;

            // House outer walls and roof.
            g.setStroke(new BasicStroke(7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(110, 140, 180));
            g.drawRoundRect(left, top, houseW, houseH, 12, 12);

            Polygon roof = new Polygon(
                    new int[]{left - 18, left + houseW / 2, left + houseW + 18},
                    new int[]{top + 8, top - 65, top + 8}, 3);
            g.setColor(new Color(45, 69, 105));
            g.fillPolygon(roof);
            g.setColor(new Color(105, 137, 183));
            g.drawPolygon(roof);

            // Room separators.
            g.setStroke(new BasicStroke(4f));
            g.setColor(new Color(75, 99, 135));
            g.drawLine(midX, top, midX, top + houseH);
            g.drawLine(left, midY, left + houseW, midY);

            drawRoom(g, left, top, houseW / 2, houseH / 2, "LIVING ROOM");
            drawRoom(g, midX, top, houseW / 2, houseH / 2, "BEDROOM");
            drawRoom(g, left, midY, houseW / 2, houseH / 2, "KITCHEN");
            drawRoom(g, midX, midY, houseW / 2, houseH / 2, "MAIN ENTRANCE");

            Light livingLight = null;
            Light bedroomLight = null;
            AirConditioner ac = findAC();
            SmartTV tv = findTV();
            SmartLock lock = findLock();

            for (SmartDevice device : devices()) {
                if (device instanceof Light light) {
                    if (device.getDeviceName().toLowerCase().contains("bed")) {
                        bedroomLight = light;
                    } else {
                        livingLight = light;
                    }
                }
            }

            // Animated room light effects.
            if (livingLight != null && livingLight.isOn()) {
                drawGlow(g, left + 45, top + 55, pulse, new Color(255, 205, 90));
            }
            if (bedroomLight != null && bedroomLight.isOn()) {
                drawGlow(g, midX + 45, top + 55, pulse, new Color(255, 205, 90));
            }

            drawBulb(g, left + 65, top + 75,
                    livingLight != null && livingLight.isOn());
            drawBulb(g, midX + 65, top + 75,
                    bedroomLight != null && bedroomLight.isOn());

            drawDeviceStatus(g, left + 25, midY + 45, "AC",
                    ac != null && ac.isOn(),
                    ac == null ? "NOT FOUND" : ac.getTemperature() + " °C");

            drawDeviceStatus(g, left + 180, top + 125, "TV",
                    tv != null && tv.isOn(),
                    tv == null ? "NOT FOUND" : "VOL " + tv.getVolume());

            boolean isLocked = lock != null && lock.isLocked();
            drawDoor(g, midX + houseW / 4 - 30, midY + 35, isLocked);

            g.setFont(new Font("Arial", Font.BOLD, 13));
            g.setColor(WHITE);
            g.drawString("LIVE HOUSE STATE", 45, 48);

            g.setFont(new Font("Arial", Font.PLAIN, 11));
            g.setColor(MUTED);
            g.drawString("The simulator reads real device objects from SmartHome.", 45, h - 38);

            g.dispose();
        }

        private void drawRoom(Graphics2D g, int x, int y, int w, int h, String name) {
            g.setColor(new Color(22, 37, 61));
            g.fillRect(x + 4, y + 4, w - 8, h - 8);
            g.setColor(new Color(126, 154, 190));
            g.setFont(new Font("Arial", Font.BOLD, 11));
            g.drawString(name, x + 18, y + 25);
        }

        private void drawGlow(Graphics2D g, int x, int y, float pulse, Color color) {
            int alpha = 35 + (int) (65 * pulse);
            for (int i = 5; i >= 1; i--) {
                int size = 22 + i * 13;
                g.setColor(new Color(color.getRed(), color.getGreen(),
                        color.getBlue(), Math.min(150, alpha / i + 15)));
                g.fillOval(x - size / 2, y - size / 2, size, size);
            }
        }

        private void drawBulb(Graphics2D g, int x, int y, boolean on) {
            g.setColor(on ? new Color(255, 208, 90) : new Color(95, 111, 133));
            g.fillOval(x, y, 23, 23);
            g.setColor(new Color(220, 228, 240));
            g.drawLine(x + 7, y + 22, x + 16, y + 22);
            g.drawLine(x + 8, y + 26, x + 15, y + 26);
            g.setFont(new Font("Arial", Font.PLAIN, 10));
            g.setColor(WHITE);
            g.drawString(on ? "LIGHT ON" : "LIGHT OFF", x - 10, y + 43);
        }

        private void drawDeviceStatus(Graphics2D g, int x, int y,
                                      String name, boolean on, String detail) {
            g.setColor(new Color(30, 48, 75));
            g.fillRoundRect(x, y, 115, 54, 10, 10);
            g.setColor(on ? GREEN : MUTED);
            g.fillOval(x + 9, y + 10, 9, 9);
            g.setColor(WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 11));
            g.drawString(name + (on ? " ACTIVE" : " OFF"), x + 24, y + 19);
            g.setFont(new Font("Arial", Font.PLAIN, 10));
            g.setColor(MUTED);
            g.drawString(detail, x + 10, y + 39);
        }

        private void drawDoor(Graphics2D g, int x, int y, boolean locked) {
            g.setColor(locked ? new Color(35, 105, 78) : new Color(130, 48, 55));
            g.fillRoundRect(x, y, 54, 78, 5, 5);
            g.setColor(WHITE);
            g.drawRoundRect(x, y, 54, 78, 5, 5);
            g.fillOval(x + 40, y + 38, 5, 5);
            g.setFont(new Font("Arial", Font.BOLD, 10));
            g.setColor(locked ? GREEN : RED);
            g.drawString(locked ? "LOCKED" : "OPEN", x - 3, y + 94);
        }
    }
}
