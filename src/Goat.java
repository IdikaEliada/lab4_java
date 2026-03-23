
public class Goat extends Animal implements Locomotion {

    public Goat(String name) {
        super(name);
    }

    // Required by Animal (abstract method)
    @Override
    protected String getSound() {
        return "bleat";
    }

    // Required by Locomotion interface
    @Override
    public String getLocomotion() {
        return "walks";
    }

    // Required by Eating interface (inherited via Animal)
    @Override
    public String eats() {
        return "grass";
    }
}
