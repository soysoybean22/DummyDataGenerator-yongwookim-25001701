package org.example.db;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Product;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * JSON 파일을 backing store로 사용하는 단순 key-value DB.
 * 키 형식: "product:{id}"
 */
public class JsonDatabase {

    private final File file;
    private final ObjectMapper mapper = new ObjectMapper();
    private Map<String, Product> store;

    public JsonDatabase(String filePath) {
        this.file = new File(filePath);
        this.store = new LinkedHashMap<>();
        load();
    }

    private void load() {
        if (!file.exists()) return;
        try {
            store = mapper.readValue(file, new TypeReference<LinkedHashMap<String, Product>>() {});
        } catch (IOException e) {
            System.err.println("[JsonDatabase] 파일 로드 실패, 빈 DB로 시작합니다: " + e.getMessage());
            store = new LinkedHashMap<>();
        }
    }

    public void save() throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, store);
    }

    public void put(String key, Product product) {
        store.put(key, product);
    }

    public Product get(String key) {
        return store.get(key);
    }

    public Map<String, Product> getAll() {
        return new LinkedHashMap<>(store);
    }

    public boolean containsKey(String key) {
        return store.containsKey(key);
    }

    public void clear() {
        store.clear();
    }

    public int size() {
        return store.size();
    }

    /** 현재 저장된 항목 수 + 1을 다음 ID로 반환 */
    public int nextId() {
        return store.size() + 1;
    }
}
