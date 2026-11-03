package bai31;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Prototype that keeps each monster's skills list independent. */
public final class Monster implements Cloneable {
    private final String type;
    private final List<String> skills;

    public Monster(String type, List<String> skills) {
        this.type = Objects.requireNonNull(type, "type");
        this.skills = new ArrayList<>(Objects.requireNonNull(skills, "skills"));
    }

    public String getType() {
        return type;
    }

    public List<String> getSkills() {
        return List.copyOf(skills);
    }

    public void learnSkill(String skill) {
        skills.add(Objects.requireNonNull(skill, "skill"));
    }

    @Override
    public Monster clone() {
        try {
            Monster original = (Monster) super.clone();
            return new Monster(original.type, original.skills);
        } catch (CloneNotSupportedException exception) {
            throw new AssertionError(exception);
        }
    }
}
