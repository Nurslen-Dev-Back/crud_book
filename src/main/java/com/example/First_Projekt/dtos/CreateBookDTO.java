package com.example.First_Projekt.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateBookDTO {
    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 5, max = 50)
    private  String title;
    @NotEmpty(message = "Author cannot be empty")
    @Size(min = 5, max = 50)
    private String author;
    @NotNull(message = "Page cannot be null")
    private int page;
    @NotNull(message = "Price cannot be null")
    private double price;
    @NotEmpty(message = "Genre cannot be empty")
    @Size(min = 5, max = 50)
    private String genre;

}
