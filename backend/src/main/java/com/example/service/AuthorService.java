package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.entity.Author;
import com.example.repository.AuthorRepository;
import com.example.exception.ResourceNotFoundException;

@Service
public class AuthorService {

	@Autowired
	private AuthorRepository authorRepository;

	public Author addAuthor(Author author) {
		return authorRepository.save(author);
	}

	public List<Author> getAllAuthors() {
		return authorRepository.findAll();
	}

	public Author updateAuthor(Long id, Author updatedAuthor) {

		Author author = authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));

		author.setAuthorName(updatedAuthor.getAuthorName());
		author.setEmailId(updatedAuthor.getEmailId());

		return authorRepository.save(author);
	}

	public void deleteAuthor(Long id) {

		Author author = authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));

		authorRepository.delete(author);
	}
}
