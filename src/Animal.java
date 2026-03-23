public abstract class Animal implements Eating {

    // A public static field — visible via Reflection without setAccessible()
    public static String CATEGORY = "domestic";

    // A private instance field — requires setAccessible(true) to read via Reflection
    private String name;

    // Abstract method — each concrete subclass must provide its own sound
    protected abstract String getSound();

    // Constructor
    public Animal(String name) {
        this.name = name;
    }

    // Standard getter and setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}