/**
 * Builds a printer and assigns the printer-specific fault when needed.
 *
 * @author Mahreen Rania
 * @author Delasi Bright-Dokosi
 * @author Martin Khlopin
 * @author Nima Khodabandelu
 * @version 2026-04-26
 */
class Printer extends Device {

    Printer(String errorType) {
        super("Printer");

        // Printer power and connectivity are fixed in this simplified model.
        power = new Component("Power", new State("on", "none"));
        connectivity = new Component("Connectivity", new State("connected", "none"));


        // The internal component changes based on the selected fault.
        if (errorType.equals("paper_jam")) {
            internal = new Component("Internal", new State("error", "paper_jam"));
        } else if (errorType.equals("no_paper")) {
            internal = new Component("Internal", new State("error", "no_paper"));
        } else if (errorType.equals("no_ink")) {
            internal = new Component("Internal", new State("error", "no_ink"));
        } else {
            internal = new Component("Internal", new State("working", "none"));
        }
    }
}