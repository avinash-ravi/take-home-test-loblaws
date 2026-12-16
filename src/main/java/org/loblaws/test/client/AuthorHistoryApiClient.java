package org.loblaws.test.client;

import org.loblaws.test.dto.Article;
import org.loblaws.test.dto.ArticleResponse;
import org.loblaws.test.dto.ArticleUser;
import org.loblaws.test.dto.ArticleUserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Component
public class AuthorHistoryApiClient {

    private final RestClient restClient;

    public AuthorHistoryApiClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<ArticleUser> getAuthorInfo(String author) {

        List<ArticleUser> articleUsers = new ArrayList<>();
        int page = 1;

        try {
            while (true) {
                ArticleUserResponse response = restClient.get()
                        .uri("/article_users?username={author}&page={num}", author, page)
                        .retrieve()
                        .body(ArticleUserResponse.class);
                if (response == null || response.data() == null || response.totalPages() == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Invalid author response");
                }
                articleUsers.addAll(response.data());
                if (page >= response.totalPages()) {
                    return articleUsers;
                }
                page++;
            }
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Failed to fetch author details", e);
        }
    }

    public List<Article> getAuthorArticleInfo(String author) {

        List<Article> articles = new ArrayList<>();
        int page = 1;
        try {
            while (true) {
                ArticleResponse response = restClient.get()
                        .uri("/articles?author={author}&page={num}", author, page)
                        .retrieve()
                        .body(ArticleResponse.class);
                if (response == null || response.data() == null || response.totalPages() == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Invalid articles response");
                }
                articles.addAll(response.data());
                if (page >= response.totalPages()) {
                    return articles;
                }
                page++;
            }
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Failed to fetch articles", e);
        }
    }
}
