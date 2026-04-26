/**
 * Builds a laptop and sets the requested error state.
 *
 * @author Mahreen Rania
 * @author Delasi Bright-Dokosi
 * @author Martin Khlopin
 * @author Nima Khodabandelu
 * @version 2026-04-26
 */
class Laptop extends Device {

    Laptop(String errorType) {
        super("Laptop");

        // Maps the requested laptop error to component states.
        if (errorType.equals("no_power")) {
            power = new Component("Power", new State("off", "no_power"));
        } else {
            power = new Component("Power", new State("on", "none"));
        }

        if (errorType.equals("no_internet")) {
            connectivity = new Component("Connectivity", new State("down", "no_internet"));
        } else {
            connectivity = new Component("Connectivity", new State("connected", "none"));
        }

        internal = new Component("Internal", new State("working", "none"));
    }
}