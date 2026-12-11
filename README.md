# EcoWatt – Smart Electricity Waste Detection System

A Java-based desktop application developed to estimate classroom electricity consumption, identify unnecessary energy usage and calculate potential electricity savings.

---

## Project Overview

Electricity is often wasted in classrooms when lights and fans remain switched ON even when the classroom is not occupied.

EcoWatt is designed to help identify such situations by analysing appliance usage and classroom occupancy details. It calculates estimated electricity consumption, detects possible wastage and displays the results through a simple graphical interface.

The application also provides analytics, usage history, classroom comparison and report generation.

## Problem Statement

In many classrooms, electrical appliances may continue operating even when they are not required. This leads to unnecessary electricity consumption and increased electricity costs.

There is a need for a simple system that can estimate energy usage and highlight possible wastage.

## Objectives

- Estimate classroom electricity consumption.
- Identify possible electricity wastage based on appliance operating hours and classroom occupancy.
- Calculate estimated daily and monthly electricity costs.
- Display energy usage through graphical analytics.
- Maintain previous analysis records.
- Compare electricity usage between classrooms.
- Generate reports for reference.

## Technologies Used

| Technology | Purpose |
|:---|:---|
| Java | Application development and backend logic |
| Java Swing | Graphical User Interface (GUI) |
| SQLite | Storing classroom analysis records |
| JDBC | Connecting Java with the SQLite database |
| Eclipse IDE | Development environment |

## Features

| Feature | Description |
|:---|:---|
| Dashboard | Enter classroom and appliance details |
| Energy Calculation | Calculate estimated electricity consumption in kWh |
| Waste Detection | Identify possible wastage using operating and occupied hours |
| Bill Estimation | Calculate estimated electricity costs |
| Potential Savings | Estimate possible savings by reducing unnecessary usage |
| Analytics | View electricity consumption through charts |
| History | Access previously saved analysis records |
| Classroom Comparison | Compare saved records across classrooms |
| Report Generation | Generate an HTML report that can be printed or saved as PDF |

## How It Works

1. Enter the classroom name.
2. Enter the number of lights and fans.
3. Provide appliance operating hours.
4. Enter the classroom occupied hours.
5. The application calculates electricity consumption.
6. The wastage detection module checks for unnecessary operating time.
7. Estimated electricity bills and potential savings are displayed.
8. The analysis can be saved and viewed later.

## Energy Calculation

The application uses the following formula:

**Energy Consumption (kWh)**

`(Number of Appliances × Power Rating × Operating Hours) / 1000`

### Assumptions Used

| Parameter | Value |
|:---|:---|
| Power rating of one light | 20 W |
| Power rating of one fan | 60 W |
| Electricity tariff | ₹8 per kWh |
| Monthly calculation period | 30 days |
| Wastage grace period | 1 hour |

The application compares appliance ON hours with classroom occupied hours. If the difference exceeds the one-hour grace period, possible electricity wastage is detected.

*Note: These are assumed values used for software-based calculations. Actual appliance ratings and electricity tariffs may vary.*

## Project Structure

```text
EcoWatt/
│
├── src/
│   ├── module-info.java
│   │
│   └── ecowatt/
│       ├── Main.java
│       ├── Dashboard.java
│       ├── EnergyCalculator.java
│       ├── WasteDetector.java
│       ├── DatabaseManager.java
│       ├── AnalyticsFrame.java
│       ├── HistoryFrame.java
│       ├── ComparisonFrame.java
│       ├── ReportGenerator.java
│       └── vvce_logo.jpg
│
├── .gitignore
└── README.md
```

## Modules Description

| File | Description |
|:---|:---|
| `Main.java` | Starts the application and initializes the database |
| `Dashboard.java` | Provides the main user interface |
| `EnergyCalculator.java` | Performs energy and electricity cost calculations |
| `WasteDetector.java` | Checks for possible electricity wastage |
| `DatabaseManager.java` | Handles SQLite database operations |
| `AnalyticsFrame.java` | Displays graphical energy analytics |
| `HistoryFrame.java` | Displays previously saved records |
| `ComparisonFrame.java` | Compares classroom analysis records |
| `ReportGenerator.java` | Generates the HTML report |

## Installation and Execution

### Prerequisites

- Java Development Kit (JDK)
- Eclipse IDE
- SQLite JDBC Driver

### Steps to Run

1. Clone or download this repository.

```bash
git clone https://github.com/sharanyashaiva/EcoWatt.git
```

2. Open Eclipse IDE.

3. Select **File → Import → Existing Projects into Workspace**.

4. Browse and select the downloaded EcoWatt project folder.

5. Add the SQLite JDBC driver to the project's Build Path.

6. Open `Main.java`.

7. Run the application as a Java Application.

## Database

EcoWatt uses SQLite to store analysis records locally.

The database helps maintain previous classroom analysis details, allowing users to access history and compare saved classroom records even after restarting the application.

## Application Type

**EcoWatt is currently a Java-based desktop software simulation.**

The application uses manually entered classroom and appliance information to perform calculations. It does not currently use physical sensors for real-time electricity monitoring.

## Future Enhancements

- Integration with IoT sensors for real-time appliance monitoring.
- Automatic detection of lights and fans left switched ON.
- Cloud-based storage of electricity consumption data.
- Alerts for unnecessary electricity usage.
- Support for additional electrical appliances.
- Improved energy monitoring and reporting.

## Project Repository

**GitHub:** [EcoWatt – Smart Electricity Waste Detection System](https://github.com/sharanyashaiva/EcoWatt)

## Developed By

**Sharanya N.**

Computer Science and Engineering

Vidyavardhaka College of Engineering, Mysuru

---

*Developed as an academic project to encourage efficient electricity usage and awareness of energy conservation.*
