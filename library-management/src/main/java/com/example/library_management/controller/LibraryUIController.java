package com.example.library_management.controller;

import java.util.HashSet;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.library_management.model.Author;
import com.example.library_management.model.Book;
import com.example.library_management.repository.AuthorRepository;
import com.example.library_management.repository.BookRepository;

import jakarta.transaction.Transactional;

@Controller
@RequestMapping("/ui")
public class LibraryUIController {
	
	private final BookRepository bookRepository;
	private final AuthorRepository authorRepository;
	
	private static final Logger logger = LoggerFactory.getLogger(LibraryUIController.class);

	public LibraryUIController(BookRepository bookRepository, AuthorRepository authorRepository) {
		this.bookRepository = bookRepository;
		this.authorRepository = authorRepository;
	}
	
	@GetMapping("/books")
	public String listBooks(Model model) {
		model.addAttribute("books",bookRepository.findAll());
		return "books";
	}
	
	@GetMapping("/authors")
	public String listAuthors(Model model) {
		model.addAttribute("authors",authorRepository.findAll());
		return "authors";
	}
	
	@GetMapping("/books/new")
	public String newBookForm(Model model) {
		model.addAttribute("book", new Book());
		model.addAttribute("authors",authorRepository.findAll());
		return "book-form";
	}
	
	@PostMapping("/books")
	@Transactional
	//transaction boundary here
	public String saveBook(@RequestParam String title, @RequestParam(required = true) List<Long> authorIds) {
		
		Book book = new Book();
		book.setTitle(title);
		bookRepository.save(book);
		
		if(authorIds != null && !authorIds.isEmpty()) {
			List<Author> authors = authorRepository.findAllById(authorIds);
			
			for(Author author : authors) {
				author.getBooks().add(book);
			}
			book.setAuthors(new HashSet<>(authors));
		}
		
		bookRepository.save(book);
		return "redirect:/ui/books";
	}
	
}
