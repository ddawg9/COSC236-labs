
package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import lab5.*;

class TestBorrowingService {

    private BorrowingService service =
            BorrowingService.getInstance();

    @Test
    void testBorrowBook() {

        Member member = new Member("Alice", service);
        Book book = new PaperBook("Dune");

        BorrowingBookResult result =
                service.borrowBook(member, book);

        assertTrue(result.isSuccess());
        assertFalse(book.getIsAvailable());
        assertEquals(1, member.borrowedBooksCount());
    }

    @Test
    void testReturnBook() {

        Member member = new Member("Alice", service);
        Book book = new PaperBook("Dune");

        service.borrowBook(member, book);

        BorrowingBookResult result =
                service.returnBook(member, book);

        assertTrue(result.isSuccess());
        assertTrue(book.getIsAvailable());
        assertEquals(0, member.borrowedBooksCount());
    }

    @Test
    void testBorrowUnavailableBook() {

        Member member = new Member("Alice", service);
        Book book = new PaperBook("Dune");

        service.borrowBook(member, book);

        BorrowingBookResult result =
                service.borrowBook(member, book);

        assertFalse(result.isSuccess());
    }

    @Test
    void testReturnUnborrowedBook() {

        Member member = new Member("Alice", service);
        Book book = new PaperBook("Dune");

        BorrowingBookResult result =
                service.returnBook(member, book);

        assertFalse(result.isSuccess());
    }
}
