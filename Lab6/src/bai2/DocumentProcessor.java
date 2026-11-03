package bai2;

import java.util.Map;
import java.util.Objects;

public abstract class DocumentProcessor {
    public final Map<String, String> process(String document) {
        Objects.requireNonNull(document, "document must not be null");
        Parser parser = createParser();
        return parser.parse(document);
    }

    protected abstract Parser createParser();
}
