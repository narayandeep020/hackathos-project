package com.homedelivery;

import java.util.function.Predicate;

public enum ItemCategory {
    KEYS_DOCUMENTS(false),
    ELECTRONICS_CHARGER(false),
    FOOD_LUNCH(false),
    MEDICINES(false),
    OTHER_ESSENTIALS(false),
    CASH(true),
    JEWELRY(true),
    HAZARDOUS(true);

    private final boolean restricted;

    ItemCategory(boolean restricted) {
        this.restricted = restricted;
    }

    public static final Predicate<ItemCategory> IS_ALLOWED =
            category -> category != null && !category.restricted;
}
