# Smart Home Automation Simulator

A Java 21 console-based Smart Home OOP project built with Maven.

## Requirements
- JDK 21 or newer
- Apache NetBeans (Maven support)

## Open in NetBeans
1. Extract `SmartHomeProject.zip`.
2. In NetBeans choose **File > Open Project**.
3. Select the extracted `SmartHomeProject` folder (the folder containing `pom.xml`).
4. Open `Main.java` under `Source Packages > com.mycompany.smarthomeproject`.
5. Right-click `Main.java` and choose **Run File**, or right-click the project and choose **Run**.

## Run from a terminal
From the project folder:

```powershell
mvn clean compile
java -cp target/classes com.mycompany.smarthomeproject.Main
```

On Windows, if Maven is not on PATH, run Maven through the Maven installation bundled with NetBeans, then run the Java command above.

## Features
- Device management: lights, air conditioner, smart TV, smart door lock
- OOP: abstraction, inheritance, encapsulation, polymorphism
- Night Mode and Away Mode
- Activity log persisted to `activity_log.txt`
- Door-unlock security alerts persisted to `security_alerts.txt`
- Security dashboard
- Estimated energy report (illustrative wattage, not real meter readings)
- Temperature automation
- Runtime device scheduling (schedules are not persisted after the program exits)
- Device usage statistics (counters reset when the program restarts)

## Notes
- The scheduler runs every second while the application is open.
- Schedule times use the computer's local 24-hour clock (`HH:mm`).
- A schedule entered for a time that has already passed will run immediately.
- The usage counters are in-memory session counters and reset on restart.
