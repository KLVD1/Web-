package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        fillTestData();
    }

    private void fillTestData() {
        products.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Хлеб", 50));
        products.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Молоко", 80));
        products.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Молоко", 80));
        products.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Ноутбук", 85000, 15));
        products.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Наушники", 2500, 50));
        products.put(UUID.randomUUID(), new FixPriceProduct(UUID.randomUUID(), "Скрепка"));

        articles.put(UUID.randomUUID(), new Article(UUID.randomUUID(), "Польза молока",
                "Молоко содержит кальций, белок и витамины группы B."));
        articles.put(UUID.randomUUID(), new Article(UUID.randomUUID(), "Как выбрать хлеб",
                "Смотрите на состав: мука, вода, соль и закваска — минимум."));
        articles.put(UUID.randomUUID(), new Article(UUID.randomUUID(), "Ноутбук для учёбы",
                "Для учёбы достаточно 16 ГБ оперативной памяти и SSD."));
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    public Collection<Searchable> getAllSearchables() {
        Collection<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(articles.values());
        return all;
    }}