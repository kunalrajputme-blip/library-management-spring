package com.library.spring;

import com.library.spring.config.LibraryProperties;
import com.library.spring.model.Book;
import com.library.spring.model.BorrowRecord;
import com.library.spring.model.Member;
import com.library.spring.service.LibraryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(LibraryService libraryService) {
        return args -> {

            System.out.println("\n=== Library System Test ===\n");

            Book book1 = new Book("978-001", "Clean Code",
                    "Robert Martin", "Engineering",
                    LocalDate.of(2008, 1, 1));
            libraryService.addBook(book1);
            System.out.println("Added: " + book1.getTitle());

            Book book2 = new Book("998-001", "Pretty Code",
                    "Robert Martin", "Engineering",
                    LocalDate.of(2008, 2, 1));
            libraryService.addBook(book2);
            System.out.println("Added: " + book2.getTitle());

            Member member = libraryService.registerMember(
                    "John", 987654329, "john@email.com");
            System.out.println("Registered: " + member.getName()
                    + " | ID: " + member.getMemberId());

            BorrowRecord record = libraryService.borrowBook(
                    member.getMemberId(), "978-001");
            System.out.println("Borrowed: 978-001 | Status: "
                    + record.getStatus());

            try {
                BorrowRecord record1 = libraryService.borrowBook(
                        member.getMemberId(), "998-001");
            } catch (library.exception.BookLimitExceededException e) {
                System.out.println("Expected error: " + e.getMessage());
            }

            try {
                libraryService.borrowBook(member.getMemberId(), "978-001");
            } catch (library.exception.BookNotAvailableException e) {
                System.out.println("Expected error: " + e.getMessage());
            }

            libraryService.returnBook(member.getMemberId(), "978-001");
            System.out.println("Returned: 978-001");

            System.out.println("\nBorrow History:");
            libraryService.getMemberBorrowHistory(member.getMemberId())
                    .forEach(r -> System.out.println(
                            "  " + r.getIsbn() + " | " + r.getStatus()));
            System.out.println("\n=== Test Complete ===");
        };
    }

}
