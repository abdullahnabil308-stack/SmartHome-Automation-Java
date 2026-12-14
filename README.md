🏠 Smart Home Automation System

A Java-based Smart Home Automation System designed to simulate and manage smart household devices through an interactive desktop dashboard.

The project demonstrates Object-Oriented Programming (OOP) principles through device management, automation modes, scheduling, security monitoring, and energy consumption reporting.

"Smart Home Banner" (assets/banner.png)

✨ Features

- Device Management: Control lights, air conditioners, smart TVs, and door locks.
- Night Mode: Apply predefined nighttime device settings.
- Away Mode: Secure the home and turn off other devices.
- Temperature Control: Configure and automate AC temperature settings.
- TV Control: Manage TV volume.
- Device Scheduling: Schedule device operations.
- Activity Logging: Track device activities.
- Security Monitoring: Generate and display security alerts.
- Energy Reports: Estimate device energy consumption.
- Usage Statistics: Monitor device usage.
- Interactive Dashboard: Manage the system through a graphical interface.

🛠️ Technologies

- Java 21
- Java Swing
- Apache Maven
- Object-Oriented Programming
- Java Collections Framework
- Java Concurrency Utilities

🧠 OOP Concepts

The project demonstrates:

- Encapsulation: Protecting device data using private attributes and controlled access.
- Inheritance: Sharing common device behavior through the "SmartDevice" base class.
- Polymorphism: Handling different device types through a common parent reference.
- Abstraction: Defining common behavior through an abstract device class.
- Method Overriding: Implementing device-specific behavior.

📂 Project Structure

SmartHomeProject/
├── src/
│   └── main/
│       └── java/
│           └── com/mycompany/smarthomeproject/
│               ├── ActivityLog.java
│               ├── AirConditioner.java
│               ├── Dashboard.java
│               ├── DeviceSchedule.java
│               ├── Light.java
│               ├── Main.java
│               ├── SecurityAlert.java
│               ├── SmartDevice.java
│               ├── SmartHome.java
│               ├── SmartLock.java
│               └── SmartTV.java
├── pom.xml
├── README.md
└── .gitignore

▶️ Getting Started

Prerequisites

- Java JDK 21
- Apache Maven

Run the Project

Clone the repository:

git clone https://github.com/abdullahnabil308-stack/SmartHome-Automation-Java.git

Navigate to the project directory:

cd SmartHome-Automation-Java

Build the project:

mvn clean package

Run the application:

java -cp target/classes com.mycompany.smarthomeproject.Main

🖥️ Screenshots

Screenshots of the application dashboard and device control interfaces will be added here.

🎯 Project Objective

The objective is to apply Java OOP concepts in a practical desktop application while demonstrating modular design, device management, automation logic, and graphical user interface development.

🚀 Future Improvements

- Real IoT hardware integration.
- Remote device control.
- Database persistence.
- User authentication.
- Advanced automation rules.

👨‍💻 Author

Abdullah Nabil

GitHub: "abdullahnabil308-stack" (https://github.com/abdullahnabil308-stack)

---

Developed as a Java Object-Oriented Programming project.
