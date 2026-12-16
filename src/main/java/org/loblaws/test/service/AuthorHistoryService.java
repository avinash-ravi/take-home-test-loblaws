package org.loblaws.test.service;

import org.loblaws.test.client.AuthorHistoryApiClient;
import org.loblaws.test.dto.Article;
import org.loblaws.test.dto.ArticleUser;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorHistoryService {

    private final AuthorHistoryApiClient authorHistoryApiClient;

    public AuthorHistoryService(AuthorHistoryApiClient authorHistoryApiClient) {
        this.authorHistoryApiClient = authorHistoryApiClient;
    }

    public List<String> getAuthorHistory(String author) {

        List<String> history = new ArrayList<>();

        for (ArticleUser articleUser : authorHistoryApiClient.getAuthorInfo(author)) {
            if (StringUtils.hasText(articleUser.about())) {
                history.add(articleUser.about());
            }
        }

        for (Article article : authorHistoryApiClient.getAuthorArticleInfo(author)) {
            if (StringUtils.hasText(article.title())) {
                history.add(article.title());
            } else if (StringUtils.hasText(article.storyTitle())) {
                history.add(article.storyTitle());
            }
        }

        return history;
    }
}
