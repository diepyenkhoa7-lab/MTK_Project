public class Tuner {
    private String description;

    public Tuner(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println(description + " on");
    }

    public void off() {
        System.out.println(description + " off");
    }

    @Override
    public String toString() {
        return description;
    }
}
