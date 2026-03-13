package com.capT.book_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.capT.book_service.Entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>{

}
