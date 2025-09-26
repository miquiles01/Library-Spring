package com.biblioteca.milkshakespeare_sb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.biblioteca.milkshakespeare_sb.entities.Books;

public interface BooksRepository extends JpaRepository<Books, Long>{

}
