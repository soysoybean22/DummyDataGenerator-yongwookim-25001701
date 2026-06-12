package org.example.db;

import org.example.model.Product;
import org.junit.jupiter.api.*;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonDatabaseTest {

    private static final String TEST_DB = "test_json_db.json";
    private JsonDatabase db;

    @BeforeEach
    void setUp() {
        new File(TEST_DB).delete();
        db = new JsonDatabase(TEST_DB);
    }

    @AfterEach
    void tearDown() {
        new File(TEST_DB).delete();
    }

    @Test
    void 새_파일이면_비어있다() {
        assertEquals(0, db.size());
        assertTrue(db.getAll().isEmpty());
    }

    @Test
    void put후_get으로_동일_객체_반환() {
        Product p = new Product("테스트 상품", 10_000, 100, "전자기기");
        db.put("product:1", p);

        Product got = db.get("product:1");
        assertNotNull(got);
        assertEquals("테스트 상품", got.getName());
        assertEquals(10_000, got.getPrice());
        assertEquals(100, got.getStock());
        assertEquals("전자기기", got.getCategory());
    }

    @Test
    void save후_reload하면_데이터_유지() throws IOException {
        db.put("product:1", new Product("상품A", 15_000, 50, "전자기기"));
        db.put("product:2", new Product("상품B", 25_000, 30, "주변기기"));
        db.save();

        JsonDatabase reloaded = new JsonDatabase(TEST_DB);
        assertEquals(2, reloaded.size());
        assertEquals("상품A", reloaded.get("product:1").getName());
        assertEquals("상품B", reloaded.get("product:2").getName());
    }

    @Test
    void nextId는_size_plus_1() {
        assertEquals(1, db.nextId());
        db.put("product:1", new Product("상품A", 10_000, 10, "전자기기"));
        assertEquals(2, db.nextId());
        db.put("product:2", new Product("상품B", 20_000, 20, "주변기기"));
        assertEquals(3, db.nextId());
    }

    @Test
    void clear후_size는_0() {
        db.put("product:1", new Product("상품A", 10_000, 10, "전자기기"));
        db.put("product:2", new Product("상품B", 20_000, 20, "주변기기"));
        db.clear();

        assertEquals(0, db.size());
        assertFalse(db.containsKey("product:1"));
    }
}
