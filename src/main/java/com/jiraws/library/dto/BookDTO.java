package com.jiraws.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class BookDTO {

    @Data
    @AllArgsConstructor
    @Builder
    public static class PostInput{
        @NotNull @NotBlank
        String bookIsbn;

        @NotNull @NotBlank
        String bookName;
        @NotNull
        Integer bookPage;
        @NotNull
        Integer bookYear;
        String bookDescription;

    }

    @Data
    @AllArgsConstructor
    @Builder
    public static class PostOuput {
        Long bookId;
        String bookIsbn;
        String bookName;
        Integer bookPage;
        Integer bookYear;
        String bookDescription;
    }

}
