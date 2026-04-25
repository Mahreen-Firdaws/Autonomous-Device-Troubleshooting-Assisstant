class Printer extends Device {

    Printer(String errorType) {
        super("Printer");

        power = new Component("Power", new State("on", "none"));
        connectivity = new Component("Connectivity", new State("connected", "none"));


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