package bai2;

import java.util.Map;

public class JsonProcessor extends DocumentProcessor {
    @Override protected Parser createParser() {
        return document -> Map.of("raw", document.trim());
    }
}
