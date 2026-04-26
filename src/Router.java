/**
 * Builds a router and sets the matching power or internet fault.
 *
 * @author Mahreen Rania
 * @author Delasi Bright-Dokosi
 * @author Martin Khlopin
 * @author Nima Khodabandelu
 * @version 2026-04-26
 */
class Router extends Device {

    Router(String errorType) {
        super("Router");

        // Maps the requested router error to component states.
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