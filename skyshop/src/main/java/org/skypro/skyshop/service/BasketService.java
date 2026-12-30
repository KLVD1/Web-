package org.skypro.skyshop.service;


import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProduct(UUID id) {
        if (storageService.getProductById(id).isEmpty()) {
            Product product = storageService.getProductById(id)
                    .orElseThrow(() -> new NoSuchProductException("Продукт с id " + id + " не найден"));
        }
        productBasket.addProduct(id);
    }

    public UserBasket getUserBasket() {
        Map<UUID, Integer> products = productBasket.getProducts();

        List<BasketItem> items = new ArrayList<>();
        products.forEach((id, quantity) ->
                storageService.getProductById(id)
                        .ifPresent(product -> items.add(new BasketItem(product, quantity))));

        return new UserBasket(items);
    }
}