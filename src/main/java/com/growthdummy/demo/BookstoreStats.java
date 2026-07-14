package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 2). */
public final class BookstoreStats {

    private BookstoreStats() {
    }

    public static int count(List<Bookstore> items) {
        return items == null ? 0 : items.size();
    }
}
