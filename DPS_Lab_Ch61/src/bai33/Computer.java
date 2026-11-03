package bai33;

import java.util.Locale;

public final class Computer {
    private final String cpu;
    private final String ram;
    private final String mainboard;
    private final String gpu;
    private final String storage;
    private final int powerSupplyWatts;

    private Computer(Builder builder) {
        cpu = builder.cpu;
        ram = builder.ram;
        mainboard = builder.mainboard;
        gpu = builder.gpu;
        storage = builder.storage;
        powerSupplyWatts = builder.powerSupplyWatts;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getCpu() {
        return cpu;
    }

    public String getRam() {
        return ram;
    }

    public String getMainboard() {
        return mainboard;
    }

    public String getGpu() {
        return gpu;
    }

    public String getStorage() {
        return storage;
    }

    public int getPowerSupplyWatts() {
        return powerSupplyWatts;
    }

    @Override
    public String toString() {
        return "Computer{"
                + "cpu='" + cpu + '\''
                + ", ram='" + ram + '\''
                + ", mainboard='" + mainboard + '\''
                + ", gpu='" + gpu + '\''
                + ", powerSupply=" + powerSupplyWatts + "W"
                + ", storage='" + storage + '\''
                + '}';
    }

    public static final class Builder {
        private String cpu;
        private String ram;
        private String mainboard;
        private String gpu;
        private String storage;
        private int powerSupplyWatts;

        public Builder cpu(String value) {
            cpu = value;
            return this;
        }

        public Builder ram(String value) {
            ram = value;
            return this;
        }

        public Builder mainboard(String value) {
            mainboard = value;
            return this;
        }

        public Builder gpu(String value) {
            gpu = value;
            return this;
        }

        public Builder storage(String value) {
            storage = value;
            return this;
        }

        public Builder powerSupplyWatts(int value) {
            powerSupplyWatts = value;
            return this;
        }

        public Computer build() {
            validateRequiredParts();
            validatePowerSupply();
            validateCompatibility();
            return new Computer(this);
        }

        private void validateRequiredParts() {
            if (cpu == null || cpu.isBlank()) {
                throw new IllegalArgumentException("CPU là bắt buộc");
            }
            if (ram == null || ram.isBlank()) {
                throw new IllegalArgumentException("RAM là bắt buộc");
            }
            if (powerSupplyWatts <= 0) {
                throw new IllegalArgumentException("PowerSupply phải lớn hơn 0W");
            }
        }

        private void validatePowerSupply() {
            boolean highPowerCpu = cpu.toUpperCase(Locale.ROOT).contains("K");
            boolean highPowerGpu = gpu != null
                    && gpu.toUpperCase(Locale.ROOT).contains("RTX 4090");

            if ((highPowerCpu || highPowerGpu) && powerSupplyWatts < 750) {
                throw new IllegalArgumentException(
                        "CPU dòng K hoặc RTX 4090 yêu cầu nguồn tối thiểu 750W");
            }
        }

        private void validateCompatibility() {
            boolean amdSocket = mainboard != null
                    && mainboard.toUpperCase(Locale.ROOT).contains("AM5");
            boolean intelCpu = cpu.toUpperCase(Locale.ROOT).contains("INTEL");

            if (amdSocket && intelCpu) {
                throw new IllegalArgumentException(
                        "Mainboard AM5 không tương thích với CPU Intel");
            }
        }
    }
}
