package com.biblioteca.milkshakespeare_sb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.milkshakespeare_sb.entities.Books;
import com.biblioteca.milkshakespeare_sb.entities.enums.User;
import com.biblioteca.milkshakespeare_sb.service.BooksService;
import com.biblioteca.milkshakespeare_sb.service.exception.Acess;
import com.biblioteca.milkshakespeare_sb.service.exception.NotFound;

@RestController
@RequestMapping(value = "/books")
public class BooksController {
	
	@Autowired
	private BooksService service;
	
	@GetMapping
	public List<Books> getAllBooks(){
		return service.findAll();
	}
	
	@GetMapping(value = "/{id}")
	public Books getById(@PathVariable Long id) {
		return service.findById(id);
	}
	
	@PostMapping
	public ResponseEntity<?> create(@RequestBody Books books, @RequestParam User user){
		/*if(user == User.CLIENT) {
			return ResponseEntity.status(403).body("Acesso negado");
		}*/
		
		Acess.permission(user, "create book");
		
		Books saveBooks = service.create(books);
		return ResponseEntity.ok(saveBooks);
		
	}
	/*public Books create(@RequestBody Books books, @RequestParam User user) {
		if(user == User.CLIENT) {
			
		}
		return service.create(books);
	}*/
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id, @RequestParam User user){
		/*if(user == User.CLIENT) {
			return ResponseEntity.status(403).body("Acesso negado");
		}*/
		
		Acess.permission(user, "delete book");
		NotFound.notFound(id);

		service.delete(id);
		return ResponseEntity.noContent().build();
	}
	/*public ResponseEntity<Void> delete(@PathVariable Long id){
		service.delete(id);
		return ResponseEntity.noContent().build();
	}*/
	
	/*public Books delete(@PathVariable Long id) {
		return service.delete(id);
	}*/
	
	@PutMapping(value = "/{id}")
	public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Books books, @RequestParam User user){
		/*if(user == User.CLIENT) {
			return ResponseEntity.status(403).body("Acesso negado");
		}*/
		
		Acess.permission(user, "update book");
		Books updateBooks = service.update(id, books);
		return ResponseEntity.ok(updateBooks);	
		
	}
	/*public Books update(@PathVariable Long id, @RequestBody Books books) {
		return service.update(id, books);
	}*/
	
	
}
