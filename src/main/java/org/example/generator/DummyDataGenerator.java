package org.example.generator;

import org.example.db.JsonDatabase;
import org.example.model.Product;

import java.io.IOException;
import java.util.*;

/**
 * 카테고리별 상품 이름 템플릿을 기반으로 랜덤 더미 데이터를 생성하고 JsonDatabase에 저장합니다.
 */
public class DummyDataGenerator {

    // 카테고리 → 상품 이름 목록
    private static final Map<String, List<String>> CATALOG = new LinkedHashMap<>();
    // 카테고리 → {최소가격, 최대가격}
    private static final Map<String, int[]> PRICE_RANGE = new HashMap<>();

    static {
        CATALOG.put("전자기기", Arrays.asList(
            "무선 블루투스 이어폰", "스마트워치", "태블릿 PC", "노트북",
            "USB-C 충전 케이블", "기계식 키보드", "무선 마우스", "27인치 모니터",
            "4K 웹캠", "무선 충전기", "보조 배터리", "게이밍 헤드셋", "블루투스 스피커"
        ));
        CATALOG.put("주변기기", Arrays.asList(
            "노트북 스탠드", "USB 허브", "모니터 암", "키보드 팜레스트",
            "마우스 패드", "케이블 정리함", "노트북 파우치", "태블릿 거치대"
        ));
        CATALOG.put("생활용품", Arrays.asList(
            "텀블러", "에코백", "향초", "디퓨저", "미니 선풍기",
            "공기청정기", "가습기", "전기포트", "체중계", "운동 매트"
        ));
        CATALOG.put("의류", Arrays.asList(
            "반팔 티셔츠", "후드 집업", "청바지", "운동화", "모자",
            "양말 세트", "니트 스웨터", "바람막이 자켓", "레깅스", "슬리퍼"
        ));
        CATALOG.put("식품", Arrays.asList(
            "원두 커피", "녹차 티백", "단백질 쉐이크", "견과류 믹스",
            "오트밀", "비타민 C", "홍삼 진액", "올리브오일", "그래놀라"
        ));

        PRICE_RANGE.put("전자기기", new int[]{5_000,  500_000});
        PRICE_RANGE.put("주변기기", new int[]{3_000,   80_000});
        PRICE_RANGE.put("생활용품", new int[]{2_000,  100_000});
        PRICE_RANGE.put("의류",     new int[]{5_000,  150_000});
        PRICE_RANGE.put("식품",     new int[]{3_000,   50_000});
    }

    private final JsonDatabase db;
    private final Random random;

    public DummyDataGenerator(JsonDatabase db) {
        this.db = db;
        this.random = new Random();
    }

    /** 재현 가능한 테스트를 위해 seed를 고정할 수 있는 생성자 */
    public DummyDataGenerator(JsonDatabase db, long seed) {
        this.db = db;
        this.random = new Random(seed);
    }

    /** 상품 하나를 랜덤으로 생성합니다 (DB 저장 없음). */
    public Product generate() {
        List<String> categories = new ArrayList<>(CATALOG.keySet());
        String category = categories.get(random.nextInt(categories.size()));
        List<String> names = CATALOG.get(category);
        String name = names.get(random.nextInt(names.size()));

        int[] range = PRICE_RANGE.get(category);
        int price = roundTo100(range[0] + random.nextInt(range[1] - range[0]));
        int stock = 1 + random.nextInt(500);

        return new Product(name, price, stock, category);
    }

    /** count개의 상품을 생성하여 반환합니다 (DB 저장 없음). */
    public List<Product> generate(int count) {
        List<Product> list = new ArrayList<>(count);
        for (int i = 0; i < count; i++) list.add(generate());
        return list;
    }

    /**
     * count개의 더미 상품을 생성하고 DB에 저장합니다.
     * 기존 데이터가 있으면 이어서 추가합니다.
     */
    public void insertIntoDb(int count) throws IOException {
        for (Product product : generate(count)) {
            db.put("product:" + db.nextId(), product);
        }
        db.save();
    }

    private int roundTo100(int price) {
        return (price / 100) * 100;
    }
}
