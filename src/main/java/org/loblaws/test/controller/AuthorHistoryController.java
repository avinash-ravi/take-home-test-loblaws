package org.loblaws.test.controller;

import org.loblaws.test.service.AuthorHistoryService;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class AuthorHistoryController {

    private final AuthorHistoryService authorHistoryService;

    public AuthorHistoryController(AuthorHistoryService authorHistoryService) {
        this.authorHistoryService = authorHistoryService;
    }

    @GetMapping("/{author}/history")
    public List<String> getAuthorHistory(@PathVariable("author") String author) {

        if (!StringUtils.hasText(author)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "author can't be blank");
        }

        return authorHistoryService.getAuthorHistory(author);
    }

}
