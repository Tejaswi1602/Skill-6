package com.klu.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    @GetMapping("/count")
    public int count() {
        return 200;
    }

    @GetMapping("/price")
    public double price() {
        return 399.99;
    }

    @GetMapping("/books")
    public List<String> books() {
        return List.of("Java", "Spring Boot", "DBMS");
    }

    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id) {
        return "Book ID: " + id;
    }

    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching: " + title;
    }
}