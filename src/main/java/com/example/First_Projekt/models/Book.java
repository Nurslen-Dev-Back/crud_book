package com.example.First_Projekt.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "book_db")
@Data
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private String genre;
    private int page;
    private double price;


}
