package com.example.book_jpa_demo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.book_jpa_demo.model.Book;

@Repository
public interface BookRepository extends CrudRepository<Book, Long> {
}
