package org.example;

import org.example.db.JsonDatabase;
import org.example.generator.DummyDataGenerator;
import org.example.model.Product;

import java.io.IOException;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {
        String dbPath  = args.length > 0 ? args[0] : "db.json";
        int    count   = args.length > 1 ? Integer.parseInt(args[1]) : 5;

        JsonDatabase db = new JsonDatabase(dbPath);
        DummyDataGenerator generator = new DummyDataGenerator(db);

        System.out.println("=== Dummy Data Generator ===");
        System.out.printf("DB 파일  : %s%n", dbPath);
        System.out.printf("생성 전  : %d 건%n", db.size());

        generator.insertIntoDb(count);

        System.out.printf("생성 후  : %d 건 (+%d)%n%n", db.size(), count);

        for (Map.Entry<String, Product> entry : db.getAll().entrySet()) {
            System.out.printf("%-12s : %s%n", entry.getKey(), entry.getValue());
        }
    }
}
