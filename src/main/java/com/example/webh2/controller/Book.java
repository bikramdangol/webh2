package com.example.webh2.controller;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

// Table annotation is needed only when we use schema for h2 table.
@Table(name = "BOOK", schema = "BIKRAM")
public record Book(@Id Integer id, String title, int pages, String author) {

}
