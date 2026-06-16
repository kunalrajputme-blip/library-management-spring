package com.library.spring.model;

import java.time.LocalDate;
import java.util.UUID;

public class BorrowRecord {
	private final String recordId;
	private final String memberId;
	private final String isbn;
	private final LocalDate borrowDate;
	private LocalDate returnDate;
	private com.library.spring.model.BorrowStatus status;

	
	public BorrowRecord(String memberId, String isbn){
		recordId = UUID.randomUUID().toString();
		borrowDate = LocalDate.now();
		this.memberId = memberId;
		this.isbn = isbn;
		returnDate = null;
		status = BorrowStatus.ACTIVE;
	}
	
	public void markAsReturned() {
		returnDate = LocalDate.now();
		status = BorrowStatus.RETURNED;
	}

	public String getRecordId() {
		return recordId;
	}

	public String getMemberId() {
		return memberId;
	}

	public String getIsbn() {
		return isbn;
	}

	public LocalDate getBorrowDate() {
		return borrowDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public BorrowStatus getStatus() {
		return status;
	}

	@Override
	public String toString() {
		return "BorrowRecord [recordId=" + recordId + ", memberId=" + memberId + ", isbn=" + isbn + ", borrowDate="
				+ borrowDate + ", returnDate=" + returnDate + ", status=" + status + "]";
	}

	
	
}
