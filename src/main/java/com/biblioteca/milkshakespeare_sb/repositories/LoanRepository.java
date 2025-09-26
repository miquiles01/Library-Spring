package com.biblioteca.milkshakespeare_sb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.biblioteca.milkshakespeare_sb.entities.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long>{

}
