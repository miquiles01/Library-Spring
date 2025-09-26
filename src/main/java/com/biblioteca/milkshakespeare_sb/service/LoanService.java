package com.biblioteca.milkshakespeare_sb.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.biblioteca.milkshakespeare_sb.entities.Books;
import com.biblioteca.milkshakespeare_sb.entities.Loan;
import com.biblioteca.milkshakespeare_sb.repositories.BooksRepository;
import com.biblioteca.milkshakespeare_sb.repositories.LoanRepository;

@Service
public class LoanService {
	
	private LoanRepository repository;
	
	public LoanService(LoanRepository repository) {
		this.repository = repository;
	}
	
	public List<Loan> findAll() {
		return repository.findAll();
	}
	
	public Loan findById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
	}
	
	public Loan create(Loan loan) {
		return repository.save(loan);
	}
	
	public Loan update(Long id, Loan loanUpdate) {
		Loan loan = findById(id);
		loan.setReturned(loanUpdate.isReturned());
		return repository.save(loan);
	}
	
	public void delete(Long id) {
		repository.deleteById(id);
	}
}
