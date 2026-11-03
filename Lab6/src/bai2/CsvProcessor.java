package bai2;

import java.util.LinkedHashMap;
import java.util.Map;

public class CsvProcessor extends DocumentProcessor {
    @Override protected Parser createParser() {
        return document -> {
            Map<String, String> result = new LinkedHashMap<>();
            String[] rows = document.split("\\R");
            if (rows.length >= 2) {
                String[] keys = rows[0].split(",");
                String[] values = rows[1].split(",");
                for (int i = 0; i < Math.min(keys.length, values.length); i++) {
                    result.put(keys[i].trim(), values[i].trim());
                }
            }
            return result;
        };
    }
}
