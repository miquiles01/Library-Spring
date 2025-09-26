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
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.milkshakespeare_sb.entities.Books;
import com.biblioteca.milkshakespeare_sb.entities.Loan;
import com.biblioteca.milkshakespeare_sb.service.LoanService;

@RestController
@RequestMapping(value = "/loan")
public class LoanController {
	
	@Autowired
	private LoanService service;
	
	@GetMapping
	public List<Loan> getAllBooks(){
		return service.findAll();
	}
	
	
	@GetMapping(value = "/{id}")
	public Loan getById(@PathVariable Long id) {
		return service.findById(id);
	}
	
	@PostMapping
	public Loan create(@RequestBody Loan loan) {
		return service.create(loan);
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping(value = "/{id}")
	public Loan update(@PathVariable Long id, @RequestBody Loan loan) {
		return service.update(id, loan);
	}
	
}
