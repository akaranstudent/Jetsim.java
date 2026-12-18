/**
 * Represents an A-10 aircraft.
 */
public class A10 extends JetSim {

    public A10() {
        super("A-10", 4, 8, 706, 5020);
    }

    @Override
    public String getDescription() {
        return "The A-10 is designed for close air support.";
    }
}