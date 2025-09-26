package com.biblioteca.milkshakespeare_sb.config;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.biblioteca.milkshakespeare_sb.entities.Books;
import com.biblioteca.milkshakespeare_sb.entities.Loan;
import com.biblioteca.milkshakespeare_sb.entities.enums.User;
import com.biblioteca.milkshakespeare_sb.repositories.BooksRepository;
import com.biblioteca.milkshakespeare_sb.repositories.LoanRepository;

@Configuration
@Profile("test")
public class LibraryConfig implements CommandLineRunner {
	
	@Autowired
	private BooksRepository booksRepository;
	
	@Autowired
	private LoanRepository loanRepository;
	
	@Override
	public void run(String... args) throws Exception {
		
		Loan loan1 = new Loan(null, (LocalDate.of(2025, 9, 25)), (LocalDate.of(2025, 10, 03)), false);
		Loan loan2 = new Loan(null, (LocalDate.of(2025, 8, 05)), (LocalDate.of(2025, 9, 03)), true);
		
		loanRepository.saveAll(Arrays.asList(loan1, loan2));
		
		Books books1 = new Books(null, "Harry Potter", "Fantasia", "JK. Rolling", 2001, false);
		books1.setLoan(loan2); // vinculando os livros aos emprestimos 
		
		Books books2 = new Books(null, "Faça um Pedido", "Romance", "Olivia Uviplais", 2022, true);
		books2.setLoan(loan2);

		Books books3 = new Books(null, "Percy Jackson - BOX", "Fantasia", "Rick Riordan", 2009, true);
		books3.setLoan(loan1);

		Books books4 = new Books(null, "Paradoxem", "Distopia", "Laura Reggiani", 2023, false);
		books4.setLoan(loan1);

		Books books5 = new Books(null, "1984", "Distopia", "George Orwell", 1949, true);
		books5.setLoan(loan1);

		
		booksRepository.saveAll(Arrays.asList(books1, books2, books3, books4, books5));
		
		loan1.getBooks().addAll(Arrays.asList(books3, books4, books5));
		loan2.getBooks().addAll(Arrays.asList(books1, books2));
		
		

		
	}
}
