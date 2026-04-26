/**
 * Base device class that stores the main parts for each device type.
 *
 * @author Mahreen Rania
 * @author Delasi Bright-Dokosi
 * @author Martin Khlopin
 * @author Nima Khodabandelu
 * @version 2026-04-26
 */
class Device {
    String name;
    Component power;
    Component connectivity;
    Component internal;

    Device(String name) {
        this.name = name;
    }

    // Kept for CLI output support; currently unused in the GUI flow.
    // This artifact remains intentionally for potential CLI implementation.
    // #FOR DEVS ONLY. Added SuppressWarnings("unused") to prevent error flags for team review - Dev note (Martin).
    @SuppressWarnings("unused")
    void displayStatus() {
        // Prints the status of each part so the device can be checked quickly.
        System.out.println("\nDevice: " + name);
        power.display();
        connectivity.display();
        internal.display();
    }

    String getError() {
        // Checks parts in priority order: power, then connectivity, then internal.
        if (!power.state.errorCode.equals("none"))
            return power.state.errorCode;

        if (!connectivity.state.errorCode.equals("none"))
            return connectivity.state.errorCode;

        if (!internal.state.errorCode.equals("none"))
            return internal.state.errorCode;

        return "none";
    }
}