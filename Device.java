class Device {
    String name;
    Component power;
    Component connectivity;
    Component internal;

    Device(String name) {
        this.name = name;
    }

    void displayStatus() {
        System.out.println("\nDevice: " + name);
        power.display();
        connectivity.display();
        internal.display();
    }

    String getError() {
        if (!power.state.errorCode.equals("none"))
            return power.state.errorCode;

        if (!connectivity.state.errorCode.equals("none"))
            return connectivity.state.errorCode;

        if (!internal.state.errorCode.equals("none"))
            return internal.state.errorCode;

        return "none";
    }
}