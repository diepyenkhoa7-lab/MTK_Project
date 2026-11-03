package bai33;

public final class ComputerBuilderDemo {
    private ComputerBuilderDemo() {
    }

    public static void main(String[] args) {
        buildValidComputer();
        rejectLowPowerForKSeriesCpu();
        rejectIntelCpuWithAmdMainboard();
    }

    private static void buildValidComputer() {
        Computer computer = Computer.builder()
                .cpu("Intel i7-13700")
                .ram("32GB DDR5")
                .mainboard("Z790 Intel")
                .gpu("RTX 4070")
                .powerSupplyWatts(750)
                .storage("2TB NVMe")
                .build();

        System.out.println("Valid configuration: " + computer);
    }

    private static void rejectLowPowerForKSeriesCpu() {
        expectInvalid("Rule 1", () -> Computer.builder()
                .cpu("Intel i9-13900K")
                .ram("32GB")
                .powerSupplyWatts(650)
                .build());
    }

    private static void rejectIntelCpuWithAmdMainboard() {
        expectInvalid("Rule 2", () -> Computer.builder()
                .cpu("Intel i5-13600")
                .ram("16GB")
                .mainboard("AM5 B650")
                .powerSupplyWatts(650)
                .build());
    }

    private static void expectInvalid(String rule, Runnable action) {
        try {
            action.run();
            throw new AssertionError(rule + " should reject this configuration");
        } catch (IllegalArgumentException expected) {
            System.out.println(rule + " rejected: " + expected.getMessage());
        }
    }
}
