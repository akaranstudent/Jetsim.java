/**
 * Represents an F/A-18 aircraft.
 */
public class F18 extends JetSim {

    public F18() {
        super("F/A-18", 5, 5, 1915, 6200);
    }

    @Override
    public String getDescription() {
        return "The F/A-18 is a multirole carrier-based fighter.";
    }
}