package bai3;

import java.util.List;

public final class PrototypeDemo {
    private PrototypeDemo() { }

    public static void run() {
        System.out.println("=== Bài 3: Prototype ===");
        ApprovalWorkflow template = new ApprovalWorkflow("Duyệt chi phí mẫu", List.of(
                new ApprovalStep("Quản lý", List.of("Lan")),
                new ApprovalStep("Kế toán", List.of("Minh"))));
        ApprovalWorkflow copy = template.copy("Duyệt chi phí dự án A");
        copy.getSteps().get(0).addApprover("Hoa");
        System.out.println(copy.getName() + ": " + copy.getSteps().get(0).getApprovers());
        System.out.println(template.getName() + ": " + template.getSteps().get(0).getApprovers());
    }
}
