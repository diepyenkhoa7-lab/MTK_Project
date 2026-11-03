package bai3;

import java.util.Objects;

public class RealDocument implements Document {
    private final String title;
    private final String content;

    public RealDocument(String title, String content) {
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.content = Objects.requireNonNull(content, "content must not be null");
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public void display() {
        System.out.println("Tài liệu: " + title);
        System.out.println(content);
    }
}
