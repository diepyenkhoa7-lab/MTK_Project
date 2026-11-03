package bai3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ApprovalWorkflow {
    private final String name;
    private final List<ApprovalStep> steps;

    public ApprovalWorkflow(String name, List<ApprovalStep> steps) {
        this.name = Objects.requireNonNull(name, "name");
        this.steps = new ArrayList<>(Objects.requireNonNull(steps, "steps"));
    }

    public String getName() { return name; }
    public List<ApprovalStep> getSteps() { return steps; }
    public ApprovalWorkflow copy(String newName) {
        List<ApprovalStep> copiedSteps = new ArrayList<>();
        for (ApprovalStep step : steps) copiedSteps.add(step.copy());
        return new ApprovalWorkflow(Objects.requireNonNull(newName, "newName"), copiedSteps);
    }
}
