package com.biblioteca.milkshakespeare_sb.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_loan")
public class Loan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private LocalDate dateLoan;
	private LocalDate devolution;
	private boolean returned = false;
	
	
	@OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
	private List<Books> books = new ArrayList<>(); // um emprestimo pode ter muitos livros
	
	public Loan() {}
	
	public Loan(Long id, LocalDate dateLoan, LocalDate devolution, boolean returned) {
		super();
		this.id = id;
		this.dateLoan = dateLoan;
		this.devolution = devolution;
		this.returned = returned;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getDateLoan() {
		return dateLoan;
	}

	public void setDateLoan(LocalDate dateLoan) {
		this.dateLoan = dateLoan;
	}

	public LocalDate getDevolution() {
		return devolution;
	}

	public void setDevolution(LocalDate devolution) {
		this.devolution = devolution;
	}

	public boolean isReturned() {
		return returned;
	}

	public void setReturned(boolean returned) {
		this.returned = returned;
	}
	

	public List<Books> getBooks() {
		return books;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Loan other = (Loan) obj;
		return Objects.equals(id, other.id);
	}
	
	

}
