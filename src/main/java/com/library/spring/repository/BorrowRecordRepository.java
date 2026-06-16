package com.library.spring.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.library.spring.model.BorrowRecord;
import library.exception.MemberNotFound;
import org.springframework.stereotype.Repository;

@Repository
public class BorrowRecordRepository {

	private final Map<String, BorrowRecord> records = new HashMap<>();

	public void addRecord(BorrowRecord record) {
		records.put(record.getRecordId(), record);
	}

	public BorrowRecord findById(String Id) {
		if (records.containsKey(Id)) {
			return records.get(Id);
		} else {
			throw new MemberNotFound("Member not found with ID: " + Id);
		}
	}

	public Collection<BorrowRecord> getAllRecords() {
		return records.values();
	}

	public List<BorrowRecord> findByMemberId(String memberId) {
		List<BorrowRecord> record = new ArrayList<>();
		for (BorrowRecord rc : records.values()) {
			if (rc.getMemberId().equals(memberId)) {
				record.add(rc);
			}
		}
		return record;
	}

}
