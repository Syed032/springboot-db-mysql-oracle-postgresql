package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.entity.Author;
import com.example.service.AuthorService;

@RestController
@RequestMapping("/authors")
public class AuthController {

	@Autowired
	private AuthorService authorService;

	@PostMapping
	public Author addAuthor(@RequestBody Author author) 
	{
		return authorService.addAuthor(author);
	}

	@GetMapping
	public List<Author> getAllAuthors() {
		return authorService.getAllAuthors();
	}

	@PutMapping("/{id}")
	public Author updateAuthor(@PathVariable Long id, @RequestBody Author author) {
		return authorService.updateAuthor(id, author);
	}

	@DeleteMapping("/{id}")
	public String deleteAuthor(@PathVariable Long id) {
		authorService.deleteAuthor(id);
		return "Author deleted successfully";
	}
}
