package bai3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ApprovalStep {
    private final String name;
    private final List<String> approvers;

    public ApprovalStep(String name, List<String> approvers) {
        this.name = Objects.requireNonNull(name, "name");
        this.approvers = new ArrayList<>(Objects.requireNonNull(approvers, "approvers"));
    }

    public String getName() { return name; }
    public List<String> getApprovers() { return approvers; }
    public void addApprover(String approver) { approvers.add(Objects.requireNonNull(approver)); }
    public ApprovalStep copy() { return new ApprovalStep(name, approvers); }
}
