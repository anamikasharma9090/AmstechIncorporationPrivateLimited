🏗️ Amstech Construction Private Limited
📌 Project Overview

Amstech Construction Private Limited is a Java-based cost estimation system designed to calculate the total cost of different types of properties such as Plots, Offices, and Flats.

The system takes property dimensions or area as input and computes the final cost by including:

Base price
Registry charges
Green tax
Society maintenance charges

This project demonstrates the use of Object-Oriented Programming (OOP) concepts and modular design.

🎯 Features
🏠 Flat cost estimation based on area
🏢 Office cost estimation using length & breadth
🌍 Plot cost estimation using dimensions
💰 Automatic calculation of:
Base price
Registry charges
Green tax
Maintenance cost
Total cost
📊 Structured and reusable code
🧩 Project Structure
1. Main Class

AmstechConstructionPrivateLimited.java

Entry point of the program
Creates objects for Plot, Office, and Flat
Calls estimation methods
2. Model Classes
📍 Plot
Stores length and breadth
Calculates area
🏢 Office
Attributes:
Length
Breadth
Method:
getAreaofOffice() → returns area
🏠 Flat
Attribute:
Area
Methods:
Getter & Setter for area
3. Estimation Class

Handles display of calculated values.

Methods:

print1() → Plot details
print2() → Office details
print3() → Flat details
4. Operation Class

Contains all calculation logic.

For Plot:
Price calculation
Registry charges
Green tax
Maintenance
Total cost
For Office:
Area-based pricing
Charges calculation
Total cost
For Flat:
Cost based on area
Additional charges
Final total cost
⚙️ Technologies Used
Java (Core Programming Language)
JDK (Java Development Kit)
NetBeans / Eclipse IDE
Object-Oriented Programming (OOP) concepts
🚀 How to Run

Clone the repository:

git clone https://github.com/your-username/amstech-construction.git
Open the project in your IDE (NetBeans/Eclipse)

Compile and run:

Run AmstechConstructionPrivateLimited.java
💡 Working Flow
Create objects for Plot, Office, and Flat
Input dimensions or area
Calculate area (if required)
Apply rates and additional charges
Display total cost
📈 Future Enhancements
GUI using Java Swing / JavaFX
Database integration
Dynamic rate updates
Web-based real estate system
