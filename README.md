# ⚡ EcoWatt – Smart Electricity Waste Detection System

**A Java-based application for monitoring classroom energy consumption, identifying possible electricity wastage, and estimating potential cost savings.**

Developed at **Vidyavardhaka College of Engineering, Mysuru**

---

## 📌 Overview

EcoWatt is a desktop-based energy analysis application designed to help educational institutions understand electricity consumption in classrooms.

The system uses user-entered information about classroom lights, fans, appliance operating hours, and occupancy hours to estimate energy consumption and identify possible electricity wastage.

It also provides cost analysis, graphical analytics, classroom comparisons, historical records, and downloadable reports.

## 🎯 Problem Statement

Electricity is often wasted in classrooms when lights and fans remain switched on even when the classrooms are unoccupied.

Without proper monitoring and analysis, institutions may find it difficult to identify unnecessary energy consumption and potential savings.

## 💡 Proposed Solution

EcoWatt provides a simple desktop application that analyzes classroom electricity usage and highlights possible wastage using predefined energy calculations.

## ✨ Key Features

- **Energy Consumption Analysis:** Estimates daily electricity consumption.
- **Electricity Waste Detection:** Identifies possible wastage based on appliance ON hours and classroom occupancy.
- **Electricity Cost Estimation:** Calculates estimated daily and monthly electricity bills.
- **Potential Savings:** Estimates possible monthly savings by reducing wastage.
- **Graphical Analytics:** Displays energy analysis through charts.
- **Classroom History:** Stores and displays previous analysis records.
- **Classroom Comparison:** Compares energy consumption and wastage across classrooms.
- **Report Generation:** Generates an HTML report that can be printed or saved as PDF.
- **Database Integration:** Stores classroom analysis records using SQLite.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application logic |
| Java Swing | Graphical user interface |
| SQLite | Database management |
| JDBC | Database connectivity |
| Eclipse IDE | Development environment |

## ⚙️ Energy Calculation

The application uses the following assumed appliance ratings:

- Each light: 20 W
- Each fan: 60 W

**Energy consumption:**

`Energy (kWh) = Total Power (W) × Operating Hours / 1000`

**Electricity cost:**

`Cost = Energy (kWh) × ₹8`

**Waste detection:**

Possible wastage is identified when appliance ON time exceeds classroom occupied time by more than one hour.

The application assumes an electricity tariff of ₹8 per unit and 30 days for monthly estimates.

## 🖥️ Application Modules

1. Dashboard
2. Energy Calculator
3. Waste Detector
4. Analytics
5. Classroom History
6. Classroom Comparison
7. Report Generator
8. SQLite Database Manager

## 🚀 How to Run

1. Install Java JDK and Eclipse IDE.
2. Clone or download this repository.
3. Import the project into Eclipse as an existing Java project.
4. Ensure the SQLite JDBC driver is added to the project build path.
5. Open `src/ecowatt/Main.java`.
6. Run the application.

The SQLite database is created automatically when the application starts.

## 📊 Important Note

EcoWatt is currently a software simulation. It uses manually entered classroom information rather than readings from physical electricity sensors.

All energy consumption, wastage, and cost values are estimates based on the assumptions described above.

## 🔮 Future Enhancements

- Integration with IoT-based energy monitoring sensors.
- Real-time electricity consumption tracking.
- Automated classroom occupancy detection.
- Cloud-based monitoring and reporting.
- Institution-wide energy usage dashboard.

## 👩‍💻 Developed By

**Sharanya N.**

Computer Science and Engineering  
Vidyavardhaka College of Engineering, Mysuru

---

⭐ If you find this project interesting, feel free to explore the repository!
