package org.loblaws.test.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ArticleUserResponse(@JsonProperty("total_pages") Integer totalPages, List<ArticleUser> data) {
}
