package ex01;

public class GuitarSpec {
    private final Builder builder;
    private final String model;
    private final Type type;
    private final Wood backWood;
    private final Wood topWood;

    public GuitarSpec(Builder builder, String model, Type type, Wood backWood, Wood topWood) {
        this.builder = builder;
        this.model = model;
        this.type = type;
        this.backWood = backWood;
        this.topWood = topWood;
    }

    public Builder getBuilder() {
        return builder;
    }

    public String getModel() {
        return model;
    }

    public Type getType() {
        return type;
    }

    public Wood getBackWood() {
        return backWood;
    }

    public Wood getTopWood() {
        return topWood;
    }

    public boolean matches(GuitarSpec otherSpec) {
        if (otherSpec == null) {
            return false;
        }

        if (builder != null && otherSpec.builder != null && builder != otherSpec.builder) {
            return false;
        }
        if (builder != null && otherSpec.builder == null) {
            return false;
        }
        if (builder == null && otherSpec.builder != null) {
            return false;
        }

        if (model != null && otherSpec.model != null && !model.equalsIgnoreCase(otherSpec.model)) {
            return false;
        }
        if (model != null && otherSpec.model == null) {
            return false;
        }
        if (model == null && otherSpec.model != null) {
            return false;
        }

        if (type != null && otherSpec.type != null && type != otherSpec.type) {
            return false;
        }
        if (type != null && otherSpec.type == null) {
            return false;
        }
        if (type == null && otherSpec.type != null) {
            return false;
        }

        if (backWood != null && otherSpec.backWood != null && backWood != otherSpec.backWood) {
            return false;
        }
        if (backWood != null && otherSpec.backWood == null) {
            return false;
        }
        if (backWood == null && otherSpec.backWood != null) {
            return false;
        }

        if (topWood != null && otherSpec.topWood != null && topWood != otherSpec.topWood) {
            return false;
        }
        if (topWood != null && otherSpec.topWood == null) {
            return false;
        }
        if (topWood == null && otherSpec.topWood != null) {
            return false;
        }

        return true;
    }
}
