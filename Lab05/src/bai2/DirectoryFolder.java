package bai2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class DirectoryFolder implements FileSystemComponent {
    private final String name;
    private final List<FileSystemComponent> children = new ArrayList<>();

    public DirectoryFolder(String name) {
        this.name = FileItem.requireName(name);
    }

    public void addComponent(FileSystemComponent component) {
        Objects.requireNonNull(component, "component must not be null");
        if (component == this) {
            throw new IllegalArgumentException("A directory cannot contain itself");
        }
        if (component instanceof DirectoryFolder
                && ((DirectoryFolder) component).containsDirectory(this)) {
            throw new IllegalArgumentException("Adding this directory would create a cycle");
        }
        children.add(component);
    }

    public boolean removeComponent(FileSystemComponent component) {
        return children.remove(component);
    }

    public List<FileSystemComponent> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        long total = 0;
        for (FileSystemComponent child : children) {
            total = Math.addExact(total, child.getSize());
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.printf("%s+ %s/ (%d bytes)%n", indent, name, getSize());
        for (FileSystemComponent child : children) {
            child.display(indent + "  ");
        }
    }

    private boolean containsDirectory(DirectoryFolder target) {
        if (this == target) {
            return true;
        }
        for (FileSystemComponent child : children) {
            if (child instanceof DirectoryFolder
                    && ((DirectoryFolder) child).containsDirectory(target)) {
                return true;
            }
        }
        return false;
    }
}
