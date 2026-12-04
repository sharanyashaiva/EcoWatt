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

\- Support for more electrical appliances.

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

