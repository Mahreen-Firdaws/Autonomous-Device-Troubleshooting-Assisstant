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