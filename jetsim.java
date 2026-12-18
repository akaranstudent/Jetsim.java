
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*   
Commenter: William Xiong   

You should have separate files for objects, like a enemy object maybe?   
You should at least have .toLowerCase and .Strip for user input, and so it doesn't immediately stop if the user types in smth wrong   
or don't immediately js stop the code, maybe a while loop ig   
have user inputs be more intuitive, like when u ask engage or evade, say what they should type   
uh   
fuel can run out and game will continue.    

Commenter: Thor F   
Good things: The simulations are good  
Bad things: It doesnt have any try excepts or other railguards for user input. Also no instructions for how to play   

*/   

/**
 * Stores the jet's resources and runs the player's flight decisions and events.
 */
public class JetSim {

    private String jet;
    private int numMissiles;
    private int numBombs;
    private int maxSpeed;
    private int fuel;

    private int maxMissiles;
    private int maxBombs;
    private int maxFuel;

    private int points;
    private int bankedPoints;

    private int enemiesDestroyed;

    private DeploymentLocation playerLocation;
    private boolean flightActive = true;


    // class constructor to initialize jet properties I like the all choices the user gets - Leo
    /**
     * Creates a jet with its starting resources and speed.
     * @param jetName the name of the jet
     * @param missileCount the starting number of missiles
     * @param bombCount the starting number of bombs
     * @param speed the maximum speed
     * @param fuelAmount the starting fuel amount
     */
    public JetSim(String jetName, int missileCount, int bombCount, int speed, int fuelAmount) {
        jet = jetName;
        numMissiles = missileCount;
        numBombs = bombCount;
        maxSpeed = speed;
        fuel = fuelAmount;
        playerLocation = null;

        maxMissiles = missileCount;
        maxBombs = bombCount;
        maxFuel = fuelAmount;

        enemiesDestroyed = 0;
    }

    /**
     * Returns a general description of the jet.
     * Subclasses override this method with their own descriptions.
     * @return a description of the jet
     */
    public String getDescription() {
        return "A general-purpose military aircraft.";
    }


    /**
     * Sets the player's current deployment location.
     * @param location the location selected by the player
     */
    public void setPlayerLocation(DeploymentLocation location)
    {
        this.playerLocation = location;
    }

    // Getters
    /** @return the name of the jet */
    public String getJet() {
        return jet;
    }

    /** @return the current number of missiles */
    public int getNumMissiles() {
        return numMissiles;
    }

    /** @return the current number of bombs */
    public int getNumBombs() {
        return numBombs;
    }

    /** @return the maximum speed of the jet */
    public int getMaxSpeed() {
        return maxSpeed;
    }

    /** @return the current fuel amount */
    public int getFuel() {
        return fuel;
    }

    /** @return the current unbanked points */
    public int getPoints() {
        return points;
    }

    /** @return the points saved by returning to base */
    public int getBankedPoints() {
        return bankedPoints;
    }

    /** @return the number of enemies destroyed in the current mission */
    public int getEnemiesDestroyed() {
        return enemiesDestroyed;
    }

    /** @return true if the flight is still active */
    public boolean isFlightActive() {
        return flightActive;
    }

    // Setters
    /** @param missileCount the new number of missiles */
    public void setNumMissiles(int missileCount) {
        numMissiles = missileCount;
    }

    /** @param bombCount the new number of bombs */
    public void setNumBombs(int bombCount) {
        numBombs = bombCount;
    }

    /** @param fuelAmount the new fuel amount */
    public void setFuel(int fuelAmount) {
        fuel = fuelAmount;
    }

    /** @param pointTotal the new current point total */
    public void setPoints(int pointTotal) {
        points = pointTotal;
    }

    /** @param bankedPointTotal the new banked points */
    public void setBankedPoints(int bankedPointTotal) {
        bankedPoints = bankedPointTotal;
    }

    /** @param enemyCount the new number of enemies destroyed */
    public void setEnemiesDestroyed(int enemyCount) {
        enemiesDestroyed = enemyCount;
    }

    /** @param active whether the flight should remain active */
    public void setFlightActive(boolean active) {
        flightActive = active;
    }

    // ===== AI-WRITTEN (yellow zone): Gson save/load. Run it, read it, change it, then log it. =====

    /** Saves the banked points to save.json using Gson. */
    public void saveProgress() {
        Gson gson = new Gson();                                  // Gson converts Java data to JSON text
        try (FileWriter writer = new FileWriter("save.json")) {  // opens the file, closes it automatically
            gson.toJson(getBankedPoints(), writer);              // writes the banked points into the file
        } catch (IOException e) {                                // runs if the file can't be written
            System.out.println("Could not save your progress.");
        }
    }

    /** Loads the banked points from save.json if the file exists. */
    public void loadProgress() {
        Gson gson = new Gson();                                  // Gson converts JSON text back to Java data
        try (FileReader reader = new FileReader("save.json")) {  // opens the file, closes it automatically
            Integer saved = gson.fromJson(reader, Integer.class); // reads the number; null if the file is empty
            if (saved != null) {                                 // only use it if something was actually read
                setBankedPoints(saved);                          // restores the banked points
            }
        } catch (IOException e) {                                // runs on the first play, when no file exists yet
            System.out.println("No saved progress found. Starting fresh.");
        } catch (JsonParseException e) {                         // runs if the file's contents are damaged
            System.out.println("Save file was damaged. Starting fresh.");
        }
    }

    // ===== end of AI-written section =====

    /** Prints an explosion stored in a 2D array. */
    public void printExplosion() {
        String[][] blast = {                          // each inner array is one row
            {"\\", " ", "|", " ", "/"},               // top of the blast
            {"-",  "-", "*", "-", "-"},               // center of the blast
            {"/",  " ", "|", " ", "\\"}               // bottom of the blast
        };
        for (String[] row : blast) {                  // go through each row
            for (String piece : row) {                // go through each piece in the row
                System.out.print(piece);              // print it on the same line
            }
            System.out.println();                     // move to the next line
        }
    }

    /** Displays the jet's current information and deployment location. */
    public void displayInfo() {
        System.out.println("");
        System.out.println("Jet Name: " + getJet());
        System.out.println("Description: " + getDescription());
        System.out.println("Number of Missiles: " + getNumMissiles());
        System.out.println("Number of Bombs: " + getNumBombs());
        System.out.println("Max Speed: " + getMaxSpeed() + " km/h");
        System.out.println("Fuel: " + getFuel() + " liters");

        if (playerLocation != null) {
            System.out.println("Deployment Location: " + playerLocation.getName());
            System.out.println("Enemies Destroyed: " + getEnemiesDestroyed() + "/" + playerLocation.getWinQuota());
        }
    }

    /** Displays the current and banked points. */
    public void displayPoints() {
        System.out.println("Current Points: " + getPoints());
        System.out.println("Banked Points: " + getBankedPoints());
    }

    // Randomly chooses an event
    /**
     * Chooses an event based on the selected deployment location.
     * Precondition: a deployment location has been selected.
     * Postcondition: an event is chosen and resources are checked if the flight remains active.
     * @param scanner reads the player's choices
     */
    public void randomEvent(Scanner scanner) {

        int eventChance = (int)(Math.random() * 100) + 1;

        if (eventChance <= playerLocation.getAircraftChance()) {
            enemyAircraft(scanner);
        } else if (eventChance <= playerLocation.getGroundChance()) {
            enemyGround(scanner);
        } else if (eventChance <= playerLocation.getUnknownAircraftChance()) {
            unknownAircraft(scanner);
        } else {
            System.out.println("No events occurred during this part of the flight.");
        }

        // PRAISE: Using flightActive to control the main loop makes game termination clear and lets events such as crashing or ending the flight stop gameplay.
        if (isFlightActive()) {
            checkResources(scanner);
        }
    }


    // Decides whether to continue flying or return to base
    /**
     * Lets the player continue flying or return to base.
     * @param scanner reads the player's choice
     */
    public void flightDecision(Scanner scanner) {

        String choice = "";

        while (!choice.equals("continue") && !choice.equals("return")) {

            System.out.print("Do you want to continue flying or return to base? Type continue or return: ");

            choice = scanner.nextLine().toLowerCase().trim();

            if (!choice.equals("continue") && !choice.equals("return")) {
                System.out.println("Invalid choice. Please type continue or return.");
            }
        }

        if ("continue".equals(choice)) {

            setFuel(getFuel() - 500);
            // SUGGESTION: Consider extracting repeated loops into a helper method to reduce duplicated code and make it cleaner.
            if (getFuel() <= 0) {
                System.out.println("You have run out of fuel and crashed before you could reach the airbase.");

                gameOver();
                return;
            }
            displayInfo();
            displayPoints();
        }
        else if ("return".equals(choice)) {

            returnToBase(scanner);
        }
    }

    // Returns to base, banks points and has option to end game without risking points
    /**
     * Refills resources and banks points when the player returns to base.
     * @param scanner reads whether the player wants to continue or end
     */
    public void returnToBase(Scanner scanner) {

        if (getEnemiesDestroyed() >= playerLocation.getWinQuota()) {

            setBankedPoints(getBankedPoints() + getPoints());

            System.out.println("Mission complete!");
            System.out.println("All points have been secured.");
        }
        else {

            setPoints(getPoints() - 200);

            if (getPoints() < 0) {
                setPoints(0);
            }

            setBankedPoints(getBankedPoints() + getPoints());

            System.out.println("Mission incomplete.");
            System.out.println("You lost 200 points for not meeting the quota.");
        }

        setPoints(0);

        setFuel(maxFuel);
        setNumMissiles(maxMissiles);
        setNumBombs(maxBombs);

        setEnemiesDestroyed(0);

        System.out.println("You have returned to base.");
        System.out.println("Your fuel and weapons have been refilled.");
        System.out.println("Points banked: " + getBankedPoints());

        displayInfo();

        String choice = "";

        while (!choice.equals("end") && !choice.equals("continue")) {

            System.out.print("Do you want to end the flight or continue? Type end or continue: ");

            choice = scanner.nextLine().toLowerCase().trim();

            if (!choice.equals("end") && !choice.equals("continue")) {
                System.out.println("Invalid choice. Please type end or continue.");
            }
        }

        if ("continue".equals(choice)) {

            System.out.println("You take off again.");

            setFlightActive(true);
        }
        else if ("end".equals(choice)) {

            gameOver();
        }
    }

    /** Ends the flight and displays the final information. */
    public void gameOver() {

        setFlightActive(false);

        System.out.println("");

        System.out.println("GAME OVER");

        displayInfo();

        saveProgress();   // AI-assisted (yellow zone): saves banked points to save.json

        System.out.println("Final Points: " + getBankedPoints());
    }

    // unknown aircraft with chance of being an enemy or ally
    /**
     * Lets the player investigate an unknown aircraft or continue flying.
     * @param scanner reads the player's choice
     */
    public void unknownAircraft(Scanner scanner) {

        String choice = "";

        while (!choice.equals("investigate") && !choice.equals("continue")) {

            System.out.print("Unknown aircraft spotted. Will you investigate or continue on your flight? Type investigate or continue: ");

            choice = scanner.nextLine().toLowerCase().trim();

            if (!choice.equals("investigate") && !choice.equals("continue")) {
                System.out.println("Invalid choice. Please type investigate or continue.");
            }
        }

        if ("investigate".equals(choice)) {

            int result = (int)(Math.random() * 2) + 1;

            if (result == 1) {

                System.out.println("You identify it as an enemy aircraft.");

                enemyAircraft(scanner);
            }
            else {

                setPoints(getPoints() + 50);

                System.out.println("You identify it as an ally.");
                System.out.println("You earned 50 points.");
            }
        }
        else if ("continue".equals(choice)) {

            System.out.println("You continue on your flight.");
        }
    }

    // enemy ground targets with normal forces and anti-air forces with chance of being destroyed or shooting down the player
    /**
     * Handles enemy ground targets and the player's choices.
     * @param scanner reads the player's choice
     */
    public void enemyGround(Scanner scanner) {

        int targetType = (int)(Math.random() * 4) + 1;

        if (targetType <= 3) {

            System.out.println("Enemy ground installation spotted.");

            String choice = "";

            while (!choice.equals("engage") && !choice.equals("continue")) {

                System.out.print("Will you engage or continue? Type engage or continue: ");

                choice = scanner.nextLine().toLowerCase().trim();

                if (!choice.equals("engage") && !choice.equals("continue")) {
                    System.out.println("Invalid choice. Please type engage or continue.");
                }
            }

            if ("engage".equals(choice)) {

                if (getNumBombs() > 0) {

                    setNumBombs(getNumBombs() - 1);
                    setEnemiesDestroyed(getEnemiesDestroyed() + 1);
                    // Shows the explosion for the destroyed enemy.
                    printExplosion();
                    setPoints(getPoints() + 100);

                    System.out.println("You destroy the enemy ground installation.");
                    System.out.println("You earned 100 points.");
                }
                else {

                    System.out.println("You have no bombs left.");
                }
            }
            else if ("continue".equals(choice)) {

                System.out.println("You continue on your flight.");
            }
        }
        else {

            System.out.println("Enemy anti-air installation spotted.");

            String choice = "";

            while (!choice.equals("engage") && !choice.equals("evade")) {

                System.out.print("Will you engage or evade? Type engage or evade: ");

                choice = scanner.nextLine().toLowerCase().trim();

                if (!choice.equals("engage") && !choice.equals("evade")) {
                    System.out.println("Invalid choice. Please type engage or evade.");
                }
            }

            if ("engage".equals(choice)) {

                if (getNumBombs() > 0) {

                    setNumBombs(getNumBombs() - 1);

                    int survivalChance = (int)(Math.random() * 100) + 1;

                    if (survivalChance <= 15) {

                        System.out.println("The anti-air installation shoots you down.");

                        gameOver();
                    }
                    else {

                        setEnemiesDestroyed(getEnemiesDestroyed() + 1);
                        // Shows the explosion for the destroyed enemy.
                        printExplosion();
                        setPoints(getPoints() + 175);

                        System.out.println("You destroy the anti-air installation.");
                        System.out.println("You earned 175 points.");
                    }
                }
                else {

                    int survivalChance = (int)(Math.random() * 100) + 1;

                    if (survivalChance <= 50) {

                        System.out.println("The anti-air installation shoots you down.");

                        gameOver();
                    }
                    else {

                        System.out.println("You have no bombs, but you survive the anti-air fire.");
                    }
                }
            }
            else if ("evade".equals(choice)) {

                System.out.println("You evade the anti-air installation.");
            }
        }
    }

    // enemy aircraft that you can shoot or evade with chance of winning or losing in a dogfight
    /**
     * Handles enemy aircraft and the player's choices.
     * @param scanner reads the player's choice
     */
    public void enemyAircraft(Scanner scanner) {

        String choice = "";

        while (!choice.equals("engage") && !choice.equals("evade")) {

            System.out.print("Enemy aircraft spotted. Will you engage or evade? Type engage or evade: ");

            choice = scanner.nextLine().toLowerCase().trim();

            if (!choice.equals("engage") && !choice.equals("evade")) {
                System.out.println("Invalid choice. Please type engage or evade.");
            }
        }

        if ("engage".equals(choice)) {

            if (getNumMissiles() > 0) {

                setNumMissiles(getNumMissiles() - 1);
                setEnemiesDestroyed(getEnemiesDestroyed() + 1);
                // Shows the explosion for the destroyed enemy.
                printExplosion();
                setPoints(getPoints() + 100);

                System.out.println("You engage the enemy aircraft successfully.");
                System.out.println("You earned 100 points.");
            }
            else {

                int dogfightResult = (int)(Math.random() * 2) + 1;

                if (dogfightResult == 1) {

                    setEnemiesDestroyed(getEnemiesDestroyed() + 1);
                    // Shows the explosion for the destroyed enemy.
                    printExplosion();
                    setPoints(getPoints() + 200);

                    System.out.println("You win in a dogfight.");
                    System.out.println("You earned 200 points.");
                }
                else {

                    System.out.println("You lose in a dogfight.");

                    gameOver();
                }
            }
        }
        else if ("evade".equals(choice)) {

            int enemySpeed = (int)(Math.random() * 1301) + 500;

            if (getMaxSpeed() > enemySpeed) {

                System.out.println("You successfully evade the enemy aircraft.");
            }
            else {

                System.out.println("You are unable to evade the enemy aircraft.");
                gameOver();
            }
        }
    }

    // Checks fuel and weapons and decide next action based on resources
    /**
     * Checks the player's resources and asks what to do next.
     * Precondition: a deployment location has been selected.
     * Postcondition: the player is prompted to continue or return, unless the flight has ended.
     * @param scanner reads the player's choice
     */
    public void checkResources(Scanner scanner) { // fuel is able to reach negative values and the game will continue until the user decides to return to base or crash - Leo
        if (!isFlightActive()) {
            return;
        }

        if (getEnemiesDestroyed() >= playerLocation.getWinQuota()) {

            System.out.println("You have destroyed enough enemies to complete the mission.");

        }

        if(getFuel() <=0){

            System.out.println("You have run out of fuel and crashed before you could reach the airbase.");

            gameOver();
            return;
        } 
        // BUG: The warning says the player MUST return, but flightDecision() still accepts "continue", allowing the player to run out of fuel and crash.
        //the choice for the user to continue and crash is a feature as otherwise the fuel cannot reach zero and crash basically garunteeing the players saftey.
        else if (getFuel() <= 500) {

            System.out.println("You are on the very last bit of fuel and MUST return to base.");

            return;
        }
        else if (getFuel() < 1000) {

            System.out.println("You are low on fuel and should return to base.");

        }

        if (getNumMissiles() <= 2 || getNumBombs() <= 2) {

            System.out.println("You are low on missiles or bombs and should return to base.");

        }

        flightDecision(scanner);

    }
}
