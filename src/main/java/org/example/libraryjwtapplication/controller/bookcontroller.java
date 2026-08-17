package org.example.libraryjwtapplication.controller;

import org.example.libraryjwtapplication.entity.book;
import org.example.libraryjwtapplication.repository.bookrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class bookcontroller {
    @Autowired
    private bookrepository b_repo;

    @GetMapping("/book")
    public book addbook(@RequestBody book Book) {
        return b_repo.save(Book);
    }

    @GetMapping("/books")
    public List<book> getallbook() {
        return b_repo.findAll();
    }
}
