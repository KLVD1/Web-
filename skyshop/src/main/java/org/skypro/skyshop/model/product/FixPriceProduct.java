package org.skypro.skyshop.model.product;

import java.util.UUID;

public class FixPriceProduct extends Product {
    private final int fixedPrice;

    public FixPriceProduct(UUID id, String name) {
        super(id, name);
        this.fixedPrice = 99;
    }

    @Override
    public int getPrice() {
        return fixedPrice;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}