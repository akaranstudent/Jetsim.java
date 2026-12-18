# Jet Simulator

## Description
Jet Simulator is a Java console-based game where the player selects a military aircraft and deployment location. The player completes missions by encountering and defeating enemy aircraft and ground targets while managing fuel, missiles, and bombs.

## Aircraft
The simulator includes three playable aircraft:
- A-10
- F-16
- F/A-18

Each aircraft is a subclass of the `JetSim` class and has its own description and starting resources.

## Main Features
- Object-oriented programming using inheritance and method overriding.
- Multiple aircraft with different starting resources.
- Deployment locations with different mission conditions.
- Random events involving enemy aircraft and ground targets.
- Fuel and weapon resource management.
- Mission quotas and a return-to-base system.
- Banked points and saved progress using the Gson library.

## How to Run
1. Make sure Java is installed.
2. Make sure the Gson library is available in the `lib` folder.
3. Compile the Java files using:

   `javac -cp lib/gson-2.15.0.jar JetSim.java A10.java F16.java F18.java DeploymentLocation.java SimRunner.java`

4. Run the simulator using:

   `java -cp .;lib/gson-2.15.0.jar SimRunner`

   On macOS or Linux, replace the semicolon (`;`) with a colon (`:`).

## Saving Progress
The simulator uses Gson to save and load banked points in `save.json`. Keep this file in the working directory when running the program.

## Project Files
- `JetSim.java` – Base class containing the main simulator logic.
- `A10.java` – A-10 aircraft subclass.
- `F16.java` – F-16 aircraft subclass.
- `F18.java` – F/A-18 aircraft subclass.
- `DeploymentLocation.java` – Represents deployment locations and their properties.
- `SimRunner.java` – Main class that starts the simulator.
- `lib/` – Contains the Gson library.
- `save.json` – Stores saved progress.
