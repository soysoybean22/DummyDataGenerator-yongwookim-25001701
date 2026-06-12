package org.example.generator;

import org.example.db.JsonDatabase;
import org.example.model.Product;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class DummyDataGeneratorTest {

    private static final String TEST_DB = "test_generator_db.json";
    private JsonDatabase db;
    private DummyDataGenerator generator;

    @BeforeEach
    void setUp() {
        new File(TEST_DB).delete();
        db = new JsonDatabase(TEST_DB);
        generator = new DummyDataGenerator(db, 42L); // 고정 seed → 재현 가능
    }

    @AfterEach
    void tearDown() {
        new File(TEST_DB).delete();
    }

    @Test
    void 단일_생성시_필드가_유효하다() {
        Product p = generator.generate();

        assertNotNull(p);
        assertFalse(p.getName().isEmpty());
        assertTrue(p.getPrice() > 0);
        assertTrue(p.getStock() >= 1 && p.getStock() <= 500);
        assertFalse(p.getCategory().isEmpty());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, 50})
    void 지정한_개수만큼_생성된다(int count) {
        List<Product> products = generator.generate(count);

        assertEquals(count, products.size());
        products.forEach(p -> {
            assertNotNull(p.getName());
            assertTrue(p.getPrice() > 0);
        });
    }

    @Test
    void insertIntoDb_후_DB에_저장된다() throws IOException {
        generator.insertIntoDb(3);

        assertEquals(3, db.size());
        Map<String, Product> all = db.getAll();
        assertTrue(all.containsKey("product:1"));
        assertTrue(all.containsKey("product:2"));
        assertTrue(all.containsKey("product:3"));
    }

    @Test
    void 기존_데이터에_이어서_추가된다() throws IOException {
        generator.insertIntoDb(3);

        // 새 인스턴스로 기존 파일 로드 후 추가
        JsonDatabase db2 = new JsonDatabase(TEST_DB);
        new DummyDataGenerator(db2).insertIntoDb(2);

        assertEquals(5, db2.size());
        assertTrue(db2.containsKey("product:4"));
        assertTrue(db2.containsKey("product:5"));
    }

    @Test
    void 가격은_100원_단위로_반올림된다() {
        for (int i = 0; i < 30; i++) {
            int price = generator.generate().getPrice();
            assertEquals(0, price % 100, "가격이 100원 단위가 아닙니다: " + price);
        }
    }

    @Test
    void 저장된_JSON_파일이_생성된다() throws IOException {
        generator.insertIntoDb(1);

        assertTrue(new File(TEST_DB).exists());
    }
}
