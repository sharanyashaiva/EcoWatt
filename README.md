⚡ EcoWatt – Smart Electricity Waste Detection System



A Java-Based Classroom Energy Monitoring and Waste Detection Application



College: Vidyavardhaka College of Engineering (VVCE), Mysuru

Department: Computer Science and Engineering

Project: EcoWatt – Smart Electricity Waste Detection System

Language: Java



\---



1\. Problem Statement



Electricity is often wasted in classrooms when lights and fans are left running even after students leave. This can happen during breaks, after college hours or when a classroom is not occupied.



In many institutions, there is no simple way to estimate how much electricity is being wasted in individual classrooms.



EcoWatt was developed to address this problem by calculating classroom energy consumption and identifying possible electricity wastage based on appliance usage and classroom occupancy.



2\. Our Solution



EcoWatt is a Java desktop application that helps estimate electricity consumption in classrooms and identify unnecessary appliance usage.



The user enters classroom details, the number of lights and fans, their operating hours and classroom occupied hours. The application processes these inputs and displays energy consumption, estimated electricity costs and potential savings.



The application also stores previous records, allowing users to view history and compare classroom consumption.



3\. Features



Feature| Description

Classroom Details| Enter classroom name and appliance information

Energy Calculation| Calculate estimated electricity consumption in kWh

Waste Detection| Identify possible wastage when appliances run longer than classroom occupancy

Electricity Bill| Estimate daily and monthly electricity costs

Potential Savings| Calculate the estimated cost that could be saved by reducing wastage

Analytics| View energy consumption through graphical representation

History| Access previously saved classroom records

Classroom Comparison| Compare energy consumption across classrooms

Report Generation| Generate an HTML report that can be printed or saved as PDF



4\. How Energy Calculation Works



EcoWatt uses the basic electrical energy calculation formula.



Energy Consumption:



Energy (kWh) = (Number of Appliances × Wattage × Operating Hours) / 1000



The application currently uses the following assumed appliance ratings:



Appliance| Assumed Power

LED Light| 20 Watts

Fan| 60 Watts



Electricity Cost:



Estimated Bill = Energy Consumption × Electricity Tariff



Current calculation assumptions:



Parameter| Value

Electricity Tariff| ₹8 per unit

Monthly Calculation| 30 days

Waste Detection Grace Period| 1 hour



These values are configurable in the source code and are used for estimation.



5\. Technology Stack



Component| Technology

Programming Language| Java

Frontend| Java Swing

Backend / Logic| Core Java

Database| SQLite

Database Connectivity| JDBC

IDE| Eclipse

Charts| Java Swing Graphics

Reports| HTML

Version Control| Git and GitHub



6\. Application Modules



Module| Purpose

Dashboard| Collect classroom and appliance details

EnergyCalculator| Calculate energy consumption and estimated bills

WasteDetector| Identify possible electricity wastage

AnalyticsFrame| Display graphical energy analytics

HistoryFrame| Display previously saved records

ComparisonFrame| Compare records between classrooms

DatabaseManager| Handle SQLite database operations

ReportGenerator| Generate classroom energy reports

Main| Start the application



7\. Project Structure



EcoWatt/

│

├── src/

│   │

│   ├── module-info.java

│   │

│   └── ecowatt/

│       │

│       ├── Main.java

│       ├── Dashboard.java

│       ├── EnergyCalculator.java

│       ├── WasteDetector.java

│       ├── AnalyticsFrame.java

│       ├── HistoryFrame.java

│       ├── ComparisonFrame.java

│       ├── DatabaseManager.java

│       ├── ReportGenerator.java

│       └── vvce\_logo.jpg

│

├── .gitignore

└── README.md



8\. Database



EcoWatt uses SQLite to store classroom energy analysis records.



The database helps maintain previous records even after the application is closed.



The saved information is used by the History and Classroom Comparison modules.



9\. How to Run the Project



Requirements:



\- Java JDK installed

\- Eclipse IDE

\- SQLite JDBC driver



Steps:



1\. Clone the repository.



git clone https://github.com/sharanyashaiva/EcoWatt.git



2\. Open Eclipse IDE.



3\. Select File → Import → Existing Projects into Workspace.



4\. Choose the cloned EcoWatt project folder.



5\. Add the SQLite JDBC driver to the project's Build Path if it is not already configured.



6\. Open "Main.java".



7\. Run the application.



10\. Project Links



Resource| Link

GitHub Repository| "EcoWatt – GitHub" (https://github.com/sharanyashaiva/EcoWatt)

Java Documentation| "Oracle Java Docs" (https://docs.oracle.com/en/java/)

SQLite Documentation| "SQLite" (https://www.sqlite.org/docs.html)

Eclipse IDE| "Eclipse Downloads" (https://www.eclipse.org/downloads/)

SQLite JDBC Driver| "Xerial SQLite JDBC" (https://github.com/xerial/sqlite-jdbc)



11\. Current Scope and Future Improvements



The current version is a software-based simulation. Energy consumption is calculated using values entered by the user rather than readings from physical sensors.



Some improvements that could be added in future versions:



\- Integration with IoT sensors for real-time electricity monitoring.

\- Automatic detection of appliance ON/OFF status.

\- Support for more electrical appliances.# ⚡ EcoWatt – Smart Electricity Waste Detection System



\### A Java-Based Classroom Energy Monitoring and Waste Detection Application



\\<p align="center">   \\\*\\\*Developed using Java | Java Swing | SQLite\\\*\\\* \\</p>



\---



\## 📌 1. About the Project



\*\*EcoWatt\*\* is a Java-based desktop application developed to estimate electricity consumption and identify unnecessary electricity usage in classrooms.



In educational institutions, lights and fans are sometimes left switched ON even when classrooms are unoccupied. This leads to unnecessary electricity consumption and increased electricity bills.



EcoWatt provides a simple way to calculate energy usage, estimate electricity wastage and understand potential cost savings.



\## 🎯 2. Objectives



\- Calculate classroom electricity consumption.

\- Identify possible electricity wastage.

\- Estimate daily and monthly electricity bills.

\- Compare energy consumption between classrooms.

\- Maintain historical energy records.

\- Generate classroom energy reports.



\## ✨ 3. Key Features



| Feature                  | Description                                                      |

| :----------------------- | :--------------------------------------------------------------- |

| \*\*Classroom Dashboard\*\*  | Enter classroom details and appliance information                |

| \*\*Energy Calculation\*\*   | Calculate electricity consumption in kWh                         |

| \*\*Waste Detection\*\*      | Identify possible wastage based on appliance and occupancy hours |

| \*\*Bill Estimation\*\*      | Calculate estimated daily and monthly electricity costs          |

| \*\*Potential Savings\*\*    | Estimate the cost that could be saved by reducing wastage        |

| \*\*Analytics\*\*            | View energy consumption through graphical representations        |

| \*\*History\*\*              | Access previously saved classroom records                        |

| \*\*Classroom Comparison\*\* | Compare consumption across different classrooms                  |

| \*\*Report Generation\*\*    | Generate an HTML report that can be printed or saved as PDF      |



\## 🧮 4. Energy Calculation



EcoWatt uses the following formula:



\*\*Energy Consumption (kWh)\*\*



`(Number of Appliances × Wattage × Operating Hours) / 1000`



\### Appliance Power Assumptions



| Appliance | Assumed Power |

| :-------- | ------------: |

| LED Light |          20 W |

| Fan       |          60 W |



\### Other Calculation Parameters



| Parameter                    |       Value |

| :--------------------------- | ----------: |

| Electricity Tariff           | ₹8 per unit |

| Monthly Calculation          |     30 days |

| Waste Detection Grace Period |      1 hour |



\*\*Estimated Electricity Bill\*\*



`Energy Consumption × Electricity Tariff`



\*Note: These are assumed values used for calculation and demonstration. Actual appliance ratings and electricity tariffs may differ.\*



\## 🛠️ 5. Technology Stack



| Component               | Technology Used |

| :---------------------- | :-------------- |

| Programming Language    | Java            |

| Frontend                | Java Swing      |

| Application Logic       | Core Java       |

| Database                | SQLite          |

| Database Connectivity   | JDBC            |

| Development Environment | Eclipse IDE     |

| Reports                 | HTML            |

| Version Control         | Git \& GitHub    |



\## 🏗️ 6. Application Modules



| Module                  | Responsibility                          |

| :---------------------- | :-------------------------------------- |

| `Main.java`             | Starts the application                  |

| `Dashboard.java`        | Main user interface                     |

| `EnergyCalculator.java` | Calculates energy consumption           |

| `WasteDetector.java`    | Identifies possible electricity wastage |

| `AnalyticsFrame.java`   | Displays energy analytics               |

| `HistoryFrame.java`     | Displays previously saved records       |

| `ComparisonFrame.java`  | Compares classroom consumption          |

| `DatabaseManager.java`  | Handles SQLite database operations      |

| `ReportGenerator.java`  | Generates classroom energy reports      |



\## 📂 7. Project Structure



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

│       ├── AnalyticsFrame.java

│       ├── HistoryFrame.java

│       ├── ComparisonFrame.java

│       ├── DatabaseManager.java

│       ├── ReportGenerator.java

│       └── vvce\_logo.jpg

│

├── .gitignore

└── README.md

```



\## 💾 8. Database



EcoWatt uses \*\*SQLite\*\* to store classroom energy analysis records.



The database allows users to access previous records even after closing and reopening the application.



These records are used by the \*\*History\*\* and \*\*Classroom Comparison\*\* modules.



\## 🚀 9. How to Run the Project



\### Prerequisites



| Requirement     | Details            |

| :-------------- | :----------------- |

| Java            | JDK installed      |

| IDE             | Eclipse IDE        |

| Database Driver | SQLite JDBC Driver |



\### Installation Steps



\*\*1. Clone the repository\*\*



```bash

git clone https://github.com/sharanyashaiva/EcoWatt.git

```



\*\*2. Open Eclipse IDE.\*\*



\*\*3. Import the project\*\*



Go to:



`File → Import → Existing Projects into Workspace`



Select the cloned EcoWatt folder.



\*\*4. Configure SQLite JDBC\*\*



Add the SQLite JDBC driver to the project's Build Path if it is not already configured.



\*\*5. Run the application\*\*



Open `Main.java` and select \*\*Run As → Java Application\*\*.



\## 🔗 10. Useful Links



| Resource              | Link                                                                  |

| :-------------------- | :-------------------------------------------------------------------- |

| \*\*GitHub Repository\*\* | \[View EcoWatt Source Code](https://github.com/sharanyashaiva/EcoWatt) |

| Java Documentation    | \[Oracle Java Docs](https://docs.oracle.com/en/java/)                  |

| SQLite Documentation  | \[SQLite Docs](https://www.sqlite.org/docs.html)                       |

| Eclipse IDE           | \[Download Eclipse](https://www.eclipse.org/downloads/)                |

| SQLite JDBC Driver    | \[Xerial SQLite JDBC](https://github.com/xerial/sqlite-jdbc)           |



\## 🔮 11. Future Enhancements



\- Integration with IoT sensors for real-time electricity monitoring.

\- Automatic detection of appliance ON/OFF status.

\- Support for additional electrical appliances.

\- Classroom-wise energy monitoring dashboards.

\- Alerts for unnecessary electricity usage.



\## 📚 12. Learning Outcomes



Through this project, I gained practical experience in:



\- Java programming and object-oriented concepts.

\- Developing desktop applications using Java Swing.

\- Database connectivity using JDBC and SQLite.

\- Implementing calculations and business logic.

\- Creating graphical analytics.

\- Generating HTML reports.

\- Using Git and GitHub for project management.



\---



\## 👩‍💻 Developed By



| Detail         | Information                                        |

| :------------- | :------------------------------------------------- |

| \*\*Name\*\*       | Sharanya N.                                        |

| \*\*Department\*\* | Computer Science and Engineering                   |

| \*\*College\*\*    | Vidyavardhaka College of Engineering, Mysuru       |

| \*\*Project\*\*    | EcoWatt – Smart Electricity Waste Detection System |



\---



\\<p align="center">

\&#x20; \\\*\\\*EcoWatt – Making classroom electricity usage easier to understand, track and improve.\\\*\\\* ⚡

\\</p>



\*This project is currently a software-based simulation. Energy consumption is calculated using manually entered appliance and classroom occupancy details; physical sensors are not integrated in the current version.\*



\- Classroom-wise energy usage dashboards.

\- Alerts when electricity wastage is detected.



12\. Learning Outcomes



While developing EcoWatt, I got practical experience with:



\- Java programming and object-oriented concepts.

\- Building desktop interfaces using Java Swing.

\- Connecting Java applications with SQLite using JDBC.

\- Performing calculations and handling user input.

\- Displaying graphical analytics.

\- Generating reports.

\- Managing and publishing a project using Git and GitHub.



\---



EcoWatt – Making classroom electricity usage easier to understand, track and improve.

