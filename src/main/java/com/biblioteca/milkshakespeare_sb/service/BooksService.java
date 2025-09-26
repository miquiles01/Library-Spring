package com.biblioteca.milkshakespeare_sb.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.biblioteca.milkshakespeare_sb.entities.Books;
import com.biblioteca.milkshakespeare_sb.repositories.BooksRepository;

@Service
public class BooksService {
	
	private BooksRepository repository;
	
	public BooksService(BooksRepository repository) {
		this.repository = repository;
	}
	
	public List<Books> findAll() {
		return repository.findAll();
	}
	
	public Books findById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
	}
	
	public Books create(Books books) {
		return repository.save(books);
	}
	
	public Books update(Long id, Books booksUpdate) {
		Books books = findById(id);
		books.setTitulo(booksUpdate.getTitulo());
		books.setGenero(booksUpdate.getGenero());
		books.setAuthor(booksUpdate.getAuthor());
		books.setAnoLancamento(booksUpdate.getAnoLancamento());
		books.setDisponivel(booksUpdate.isDisponivel());
		return repository.save(books);
	}
	
	public void delete(Long id) {
		repository.deleteById(id);
	}
}
