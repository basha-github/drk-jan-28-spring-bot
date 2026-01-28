package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;

@RestController
public class BookController {
	
	@Autowired
	BookService bookService;
	
	
	@PostMapping("/tata/book")
	public String addNewBook(@RequestBody  Book bookData) {
		
		bookService.saveNewBook(bookData);
		
		return "successfully saved new book";
	}

}
