package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BookstoreService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Bookstore> items = new ArrayList<>();
    private long seq = 0;

    public List<Bookstore> findAll() {
        return items;
    }

    public Bookstore create(String name) {
        Bookstore item = new Bookstore(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Bookstore item) {
        System.out.println("created bookstore " + item.getId());
    }
}
