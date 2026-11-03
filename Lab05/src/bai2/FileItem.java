package bai2;

import java.util.Objects;

public class FileItem implements FileSystemComponent {
    private final String name;
    private final long size;

    public FileItem(String name, long size) {
        this.name = requireName(name);
        if (size < 0) {
            throw new IllegalArgumentException("File size must not be negative");
        }
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public void display(String indent) {
        System.out.printf("%s- %s (%d bytes)%n", indent, name, size);
    }

    static String requireName(String name) {
        Objects.requireNonNull(name, "name must not be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        return name;
    }
}
