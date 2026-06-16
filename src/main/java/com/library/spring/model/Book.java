package com.library.spring.model;

import java.time.LocalDate;
import java.util.Objects;

public class Book {
	private String isbn;
	private final String title;
	private String author;
	private String bookType;
	private LocalDate publicationDate;
	
	public Book(String isbn, String title, String author, String bookType, LocalDate publicationDate) {
		this.isbn = isbn;
		this.title = title;
		this.author = author;
		this.bookType = bookType;
		this.publicationDate = publicationDate;
	}
	
	
	@Override
	public String toString() {
		return "Book [ isbn = " + isbn + ", title = " + title + ", author = "
				+ author + ", bookType = " + bookType + ", publicationDate = "
				+ publicationDate + "]";			
	}
	
	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(o == null || getClass() != o.getClass()) return false;
		Book book = (Book) o;
		return Objects.equals(isbn, book.isbn);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(isbn);
	}


	public String getIsbn() {
		return isbn;
	}




	public String getAuthor() {
		return author;
	}



	public String getBookType() {
		return bookType;
	}




	public LocalDate getPublicationDate() {
		return publicationDate;
	}




	public String getTitle() {
		return title;
	}
	
	

}
