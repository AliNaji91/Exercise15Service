package com.example.exercise15service.Model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {


    @NotEmpty(message = "id: Cannot be null")
    private String id;

    @NotEmpty(message = "title: cannot be null")
    @Size(max = 100 , message = "title: maximum length is 100")
    private String title;

    @NotEmpty(message = "author: cannot be null")
    @Size(min = 5 , message = "author: length must be more than 4")
    @Size(max = 20 , message = "author: maximum length is 20")
    private String author;

    @NotEmpty(message = "content: cannot be null")
    @Size(min = 201 , message = "content: length must be more than 200")
    private String content;

    @NotEmpty(message = "category: cannot be null")
    @Pattern(regexp = "^(politics|sports|technology)$" , message = "category: must be politics,sports or technology only")
    private String category;

    @NotEmpty(message = "imageUrl: cannot be null")
    @Pattern(regexp = "^https://.+$",message = "imageUrl: must start with https://")
    private String imageUrl;

    @AssertFalse
    private boolean isPublished;


    @NotNull(message = "publishDate: cannot be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @FutureOrPresent(message = "publishDate: must be Future or Present")
    private LocalDate publishDate;
}
