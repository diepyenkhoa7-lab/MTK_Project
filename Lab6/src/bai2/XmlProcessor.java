package bai2;

import java.util.Map;

public class XmlProcessor extends DocumentProcessor {
    @Override protected Parser createParser() {
        return document -> Map.of("raw", document.trim());
    }
}
