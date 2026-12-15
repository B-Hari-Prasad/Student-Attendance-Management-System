/**
 * Abstract parent class for everyone who uses the system.
 * Demonstrates: encapsulation (private fields) and abstraction (abstract method).
 */
public abstract class User {

    private final int id;       // set once when the object is created, never changed
    private String name;

    protected User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Every child class must supply its own version (abstraction + polymorphism).
    public abstract void showProfile();
}
