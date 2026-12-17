
import java.util.Scanner;

/**
 * Runs the Jet Simulator and lets the player choose a jet and location.
 */
public class SimRunner {

    /**
     * Starts the simulator and handles the player's choices.
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Creates the different aircraft using inheritance.
        A10 a10 = new A10();
        F16 f16 = new F16();
        F18 f18 = new F18();

        System.out.println("Welcome to the Jet Simulator! To play, you will choose a jet along with a location to deploy at and engage in various missions. Your goal is to destroy enemy targets and earn points. Be careful, as running out of fuel can lead to mission failure while running out of weapons puts you at higher risk. Returning to base refuels/rearms and secures your points permanently but returning without meeting quota causes you to lose points. Enter your choices as seen on the screen");

        System.out.println("Please enter the name of a jet to fly:");

        // Polymorphism: different aircraft stored in a JetSim array.
        JetSim[] jets = {a10, f16, f18};

        for (int i = 0; i < jets.length; i++) {
            jets[i].displayInfo();
            System.out.println("");
        }

        String choice = scanner.nextLine().toLowerCase().trim();

        // Input validation while loop
        while (!choice.equals("a-10") && !choice.equals("f-16") && !choice.equals("f/a-18")) {
            System.out.println("Invalid jet choice. Please type A-10, F-16, or F/A-18.");
            System.out.print("Please enter the name of a jet to fly: ");
            choice = scanner.nextLine().toLowerCase().trim();
        }

        JetSim playerJet;

        switch (choice) {
            case "a-10":
                playerJet = a10;
                break;

            case "f-16":
                playerJet = f16;
                break;

            case "f/a-18":
                playerJet = f18;
                break;

            default:
                return;
        }

        /**
         * Creates the deployment locations available to the player.
         */
        // QUESTION: Why did you choose these specific chances for the deployment locations?
        DeploymentLocation coastalBase = new DeploymentLocation("Coastal Base", 3);
        DeploymentLocation desertBase = new DeploymentLocation("Desert Base", 10, 30, 45, 4);
        DeploymentLocation mountainBase = new DeploymentLocation("Mountain Base", 20, 30, 40, 5);

        // Object array created using new Type[size]
        DeploymentLocation[] locations = new DeploymentLocation[3];
        locations[0] = coastalBase;
        locations[1] = desertBase;
        locations[2] = mountainBase;

        DeploymentLocation playerLocation;

        // Primitive array created using new Type[size]
        int[] missionQuotas = new int[locations.length];

        // Enhanced for-each loop
        int quotaIndex = 0;
        for (DeploymentLocation location : locations) {
            missionQuotas[quotaIndex] = location.getWinQuota();
            quotaIndex++;
        }

        /**
         * Tests the location methods using the created location array.
         */
        int locationsMeetingQuota =
            DeploymentLocation.countLocationsWithQuota(locations, 3);

        DeploymentLocation foundLocation =
            DeploymentLocation.findLocationByName(locations, "Coastal Base");

        double averageQuota =
            DeploymentLocation.calculateAverageQuota(locations);

        System.out.println("Locations meeting the minimum quota: " + locationsMeetingQuota);

        if (locationsMeetingQuota < 0 || averageQuota < 0
                || (foundLocation != null && foundLocation.getWinQuota() < 0)) {
            throw new IllegalStateException("Invalid deployment location data.");
        }

        System.out.println("Total deployment locations created: "
                + DeploymentLocation.getLocationsCreated());

        System.out.println("Choose a location to deploy to: Coastal Base, Desert Base, or Mountain Base.");
        System.out.println("");

        for (int i = 0; i < locations.length; i++) {
            System.out.println(locations[i].toString());
            System.out.println("");
        }

        String choice2 = scanner.nextLine().toLowerCase().trim();

        while (!choice2.equals("coastal base") && !choice2.equals("desert base") && !choice2.equals("mountain base")) {
            System.out.println("Invalid location choice. Please type Coastal Base, Desert Base, or Mountain Base.");
            System.out.print("Please enter the name of a location to deploy to: ");
            choice2 = scanner.nextLine().toLowerCase().trim();
        }

        switch (choice2) {
            case "coastal base":
                playerLocation = locations[0];
                break;

            case "desert base":
                playerLocation = locations[1];
                break;

            case "mountain base":
                playerLocation = locations[2];
                break;

            default:
                return;
        }

        // Sets the selected location for the player's jet.
        playerJet.setPlayerLocation(playerLocation);

        // Loads saved banked points into the chosen jet before the game loop starts.
        playerJet.loadProgress();
        playerJet.displayInfo();

        // Dynamic game loop controlled by the flightActive boolean
        while (playerJet.isFlightActive()) {

            playerJet.randomEvent(scanner);

            // Conditional inside the loop changes whether the loop continues
            if (!playerJet.isFlightActive()) {
                break;
            }
        }

        scanner.close();
    }
}
