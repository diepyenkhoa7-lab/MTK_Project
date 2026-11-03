public class Amplifier {
    private String description;

    public Amplifier(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println(description + " on");
    }

    public void off() {
        System.out.println(description + " off");
    }

    public void setVolume(int level) {
        System.out.println(description + " volume set to " + level);
    }

    @Override
    public String toString() {
        return description;
    }
}
