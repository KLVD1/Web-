package org.skypro.skyshop.service;


import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;
import java.util.Optional;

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
        UUID id = UUID.randomUUID();
        products.put(id, new SimpleProduct(id, "Хлеб", 50));

        id = UUID.randomUUID();
        products.put(id, new SimpleProduct(id, "Молоко", 80));

        id = UUID.randomUUID();
        products.put(id, new SimpleProduct(id, "Молоко", 80));

        id = UUID.randomUUID();
        products.put(id, new DiscountedProduct(id, "Ноутбук", 85000, 15));

        id = UUID.randomUUID();
        products.put(id, new DiscountedProduct(id, "Наушники", 2500, 50));

        id = UUID.randomUUID();
        products.put(id, new FixPriceProduct(id, "Скрепка"));

        UUID articleId = UUID.randomUUID();
        articles.put(articleId, new Article(articleId, "Польза молока",
                "Молоко содержит кальций, белок и витамины группы B."));
        articleId = UUID.randomUUID();
        articles.put(articleId, new Article(articleId, "Как выбрать хлеб",
                "Смотрите на состав: мука, вода, соль и закваска — минимум."));
        articleId = UUID.randomUUID();
        articles.put(articleId, new Article(articleId, "Ноутбук для учёбы",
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
    }
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}