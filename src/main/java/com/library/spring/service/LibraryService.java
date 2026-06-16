package com.library.spring.service;

import com.library.spring.config.LibraryProperties;
import com.library.spring.model.Book;
import com.library.spring.model.BorrowRecord;
import com.library.spring.model.BorrowStatus;
import com.library.spring.model.Member;
import com.library.spring.repository.BookRepository;
import com.library.spring.repository.BorrowRecordRepository;
import com.library.spring.repository.MemberRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class LibraryService {

	private final BookRepository bookRepository;
	private final MemberRepository memberRepository;
	private final BorrowRecordRepository borrowRecordRepository;
	private final LibraryProperties libraryProperties;

	public LibraryService(BookRepository bookRepository, MemberRepository memberRepository,
						  BorrowRecordRepository borrowRecordRepository, LibraryProperties libraryProperties) {
		this.bookRepository = bookRepository;
		this.memberRepository = memberRepository;
		this.borrowRecordRepository = borrowRecordRepository;
		this.libraryProperties = libraryProperties;
	}

	public void addBook(Book book) {
		if (bookRepository.existsByIsbn(book.getIsbn())) {
			throw new library.exception.DuplicateBookException("Book is already present.");
		} else {
			bookRepository.addBook(book);
		}
	}

	public Member registerMember(String name, int number, String email) {
		Member member = new Member(name, number, email);
		memberRepository.addMember(member);
		return member;
	}

	public BorrowRecord borrowBook(String memberId, String isbn) {
		Member member = memberRepository.findById(memberId);
		bookRepository.findByIsbn(isbn);
		if (isBookCurrentlyBorrowed(isbn)) {
			throw new library.exception.BookNotAvailableException("Sorry! Book Not Available");
		}
		BorrowRecord record = new BorrowRecord(memberId, isbn);
		member.borrowBook(isbn, libraryProperties.getMaxBorrowLimit());
		borrowRecordRepository.addRecord(record);
		return record;

	}

	private boolean isBookCurrentlyBorrowed(String isbn) {
		for (BorrowRecord b : borrowRecordRepository.getAllRecords()) {
			if (b.getIsbn().equals(isbn) && b.getStatus() == BorrowStatus.ACTIVE) {
				return true;
			}
		}
		return false;
	}

	public void returnBook(String memberId, String isbn) {
		Member member = memberRepository.findById(memberId);
		BorrowRecord record = findActiveBorrowRecord(memberId, isbn);
		record.markAsReturned();
		member.returnBook(isbn);
	}

	private BorrowRecord findActiveBorrowRecord(String memberId, String isbn) {
		for (BorrowRecord b : borrowRecordRepository.findByMemberId(memberId)) {
			if (b.getIsbn().equals(isbn) && b.getStatus() == BorrowStatus.ACTIVE) {
				return b;
			}

		}
		throw new library.exception.BookNotIssuedException("Book not issued");
	}

	public Collection<Book> getAllBooks() {
		return bookRepository.getAllBooks();
	}

	public List<BorrowRecord> getMemberBorrowHistory(String memberId) {
		memberRepository.findById(memberId);
		return borrowRecordRepository.findByMemberId(memberId);
	}

	@PostConstruct
	public void validateConfig() {
		if(libraryProperties.getMaxBorrowLimit() <= 0) {
			throw new IllegalArgumentException("Max borrow limit must be greater than 0");
		}
		System.out.println("Max borrow limit is " + libraryProperties.getMaxBorrowLimit());
	}
}
