package com.petstore.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Pet(
        long id,
        Category category,
        String name,
        List<String> photoUrls,
        List<Tag> tags,
        String status
) {
}
