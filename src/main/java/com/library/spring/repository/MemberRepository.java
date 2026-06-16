package com.library.spring.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.library.spring.model.Member;
import library.exception.BookNotFoundException;
import library.exception.MemberNotFound;
import org.springframework.stereotype.Repository;


@Repository
public class MemberRepository {
	private final Map<String, Member> members = new HashMap<>();
	
	public void addMember(Member member) {
		members.put(member.getMemberId(), member);
	}
	
	public Member findById(String Id) {
		if(members.containsKey(Id)) {
			return members.get(Id);
		} else {
			throw new MemberNotFound("Member not found with ID: " + Id);
		}
	}
	
	public Collection<Member> getAllMembers() {
		return members.values();
	}
	
	
	public boolean existsById(String Id) {
		return members.containsKey(Id);
	}
	
}
