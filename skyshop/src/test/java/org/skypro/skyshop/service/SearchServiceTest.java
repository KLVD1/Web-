package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    StorageService storageService;

    @InjectMocks
    SearchService searchService;

    private final UUID productId = UUID.randomUUID();

    private void givenStorage(Searchable... items) {
        when(storageService.getAllSearchables()).thenReturn(List.of(items));
    }

    @Test
    void search_whenStorageIsEmpty_returnsEmptyList() {
        givenStorage();

        assertTrue(searchService.search("молоко").isEmpty());
    }

    @Test
    void search_whenStorageHasObjectsButNoMatch_returnsEmptyList() {
        givenStorage(
                new SimpleProduct(productId, "Хлеб", 50),
                new Article(UUID.randomUUID(), "Ноутбук для учёбы", "16 ГБ и SSD")
        );

        assertTrue(searchService.search("молоко").isEmpty());
    }

    @Test
    void search_whenMatchingObjectExists_returnsResult() {
        givenStorage(new SimpleProduct(productId, "Молоко", 80));

        Collection<SearchResult> result = searchService.search("молоко");

        assertEquals(1, result.size());
        SearchResult found = result.iterator().next();
        assertEquals(productId, found.getId());
        assertEquals("Молоко", found.getName());
    }

    @Test
    void search_isCaseInsensitive() {
        givenStorage(new SimpleProduct(productId, "Молоко", 80));

        assertFalse(searchService.search("МОЛОКО").isEmpty());
    }

    @Test
    void search_partialMatch_findsObject() {
        givenStorage(new SimpleProduct(productId, "Молоко", 80));

        assertFalse(searchService.search("мол").isEmpty());
    }
}