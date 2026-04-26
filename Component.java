/**
 * Holds one device part and the state it is in.
 *
 * @author Mahreen Rania
 * @author Delasi Bright-Dokosi
 * @author Martin Khlopin
 * @author Nima Khodabandelu
 * @version 2026-04-26
 */
class Component {
    String name;
    State state;

    Component(String name, State state) {
        this.name = name;
        this.state = state;
    }

    void display() {
        System.out.println(name + " -> Status: " + state.status +
                ", Error: " + state.errorCode);
    }
}