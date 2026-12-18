/**
 * Represents an F-16 aircraft.
 */
public class F16 extends JetSim {

    public F16() {
        super("F-16", 6, 4, 2120, 3160);
    }

    @Override
    public String getDescription() {
        return "The F-16 is a versatile multirole fighter.";
    }
}