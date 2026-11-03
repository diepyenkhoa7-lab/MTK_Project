package bai2;

public class FileSystemDemo {
    private FileSystemDemo() {
    }

    public static void main(String[] args) {
        runDemo();
    }

    public static void runDemo() {
        DirectoryFolder root = new DirectoryFolder("Lab05");
        DirectoryFolder source = new DirectoryFolder("src");
        DirectoryFolder docs = new DirectoryFolder("docs");

        source.addComponent(new FileItem("App.java", 1200));
        source.addComponent(new FileItem("README.md", 800));
        docs.addComponent(new FileItem("assignment.pdf", 5000));

        root.addComponent(source);
        root.addComponent(docs);
        root.addComponent(new FileItem("notes.txt", 300));

        root.display("");
        System.out.println("Tổng dung lượng: " + root.getSize() + " bytes");
    }
}
