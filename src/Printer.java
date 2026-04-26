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
        internal = switch (errorType) {
            case "paper_jam" -> new Component("Internal", new State("error", "paper_jam"));
            case "no_paper" -> new Component("Internal", new State("error", "no_paper"));
            case "no_ink" -> new Component("Internal", new State("error", "no_ink"));
            default -> new Component("Internal", new State("working", "none"));
        };
    }
}