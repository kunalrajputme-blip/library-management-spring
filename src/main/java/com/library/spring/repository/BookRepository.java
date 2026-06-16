package com.library.spring.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.library.spring.model.Book;
import library.exception.BookNotFoundException;
import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {

	private final Map<String, Book> books = new HashMap<>();
	
	public void addBook(Book book) {
		books.put(book.getIsbn(), book);
	}
	
	public Book findByIsbn(String Isbn) {
		if(books.containsKey(Isbn)) {
			return books.get(Isbn);
		} else {
			throw new BookNotFoundException("Book not found with ISBN: " + Isbn);
		}
	}
	
	public Collection<Book> getAllBooks() {
		return books.values();
	}
	
	public void removeBook(String Isbn) {
		findByIsbn(Isbn);
		books.remove(Isbn);
	}
	
	public boolean existsByIsbn(String Isbn) {
		return books.containsKey(Isbn);
	}
	
	
	
}