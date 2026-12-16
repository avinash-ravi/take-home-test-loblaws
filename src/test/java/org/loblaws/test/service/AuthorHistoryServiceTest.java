package org.loblaws.test.service;

import org.junit.jupiter.api.Test;
import org.loblaws.test.client.AuthorHistoryApiClient;
import org.loblaws.test.dto.Article;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AuthorHistoryServiceTest {

    private final AuthorHistoryApiClient client = mock(AuthorHistoryApiClient.class);
    private final AuthorHistoryService service = new AuthorHistoryService(client);

    @Test
    void usesStoryTitleWhenTitleIsMissing() {
        when(client.getAuthorInfo("patricktomas")).thenReturn(List.of());
        when(client.getAuthorArticleInfo("patricktomas")).thenReturn(List.of(
                new Article(null, "First"), new Article("", "Second")));

        assertEquals(List.of("First", "Second"), service.getAuthorHistory("patricktomas"));
    }
}
