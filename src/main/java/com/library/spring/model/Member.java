package com.library.spring.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Member {
	private final String memberId;
	private String name;
	private String email;
	private int number;
	private Set<String> borrowedBookIsbns;
	//private static final int limit = 3;

	public Member(String name, int number, String email) {
		memberId = UUID.randomUUID().toString();
		this.name = name;
		this.number = number;
		this.email = email;
		this.borrowedBookIsbns = new HashSet<>();
	}

	public void borrowBook(String isbn,int limit) {

		if (canBorrowMore(limit)) {
			borrowedBookIsbns.add(isbn);
		} else {
			throw new library.exception.BookLimitExceededException("Borrow limit reached");
		}

	}

	@Override
	public String toString() {
		return "Member{" +
				"borrowedBookIsbns=" + borrowedBookIsbns +
				", memberId='" + memberId + '\'' +
				", name='" + name + '\'' +
				", email='" + email + '\'' +
				", number=" + number +
				'}';
	}

	public boolean canBorrowMore(int limit) {
		return borrowedBookIsbns.size() < limit;
	}

	public void returnBook(String isbn) {
		borrowedBookIsbns.remove(isbn);
	}

	public String getMemberId() {
		return memberId;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public int getNumber() {
		return number;
	}

	public Set<String> getBorrowedBookIsbns() {
		return borrowedBookIsbns;
	}

	/*public static int getLimit() {
		return limit;
	}*/
	
	

}
