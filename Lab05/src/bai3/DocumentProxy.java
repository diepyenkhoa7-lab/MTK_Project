package bai3;

import java.util.Objects;
import java.util.function.Supplier;

public class DocumentProxy implements Document {
    private final String title;
    private final Supplier<String> contentLoader;
    private RealDocument realDocument;

    public DocumentProxy(String title, Supplier<String> contentLoader) {
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.contentLoader = Objects.requireNonNull(
                contentLoader, "contentLoader must not be null");
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getContent() {
        return getRealDocument().getContent();
    }

    @Override
    public void display() {
        getRealDocument().display();
    }

    public boolean isLoaded() {
        return realDocument != null;
    }

    private RealDocument getRealDocument() {
        if (realDocument == null) {
            realDocument = new RealDocument(title, contentLoader.get());
        }
        return realDocument;
    }
}
