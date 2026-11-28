
package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import lab5.*;

class TestBorrowingResults {

    private BorrowingService service =
            BorrowingService.getInstance();

    @Test
    void testSuccessfulBorrow() {

        Member member = new Member("Alice", service);
        Book book = new PaperBook("Dune");

        BorrowingBookResult result =
                service.borrowBook(member, book);

        assertTrue(result.isSuccess());
        assertEquals("Book borrowed successfully.",
                result.getMessage());
        assertFalse(book.getIsAvailable());
    }

    @Test
    void testBorrowAlreadyBorrowedBook() {

        Member member = new Member("Alice", service);
        Book book = new PaperBook("Dune");

        service.borrowBook(member, book);

        BorrowingBookResult result =
                service.borrowBook(member, book);

        assertFalse(result.isSuccess());
        assertEquals("Member has already borrowed this book.",
                result.getMessage());
    }

    @Test
    void testBookBorrowedByAnotherMember() {

        Member alice = new Member("Alice", service);
        Member bob = new Member("Bob", service);

        Book book = new PaperBook("Dune");

        service.borrowBook(alice, book);

        BorrowingBookResult result =
                service.borrowBook(bob, book);

        assertFalse(result.isSuccess());
        assertEquals("Book is unavailable.", result.getMessage());
    }

    @Test
    void testBorrowingLimit() {

        Member member = new Member("Alice", service);

        service.borrowBook(member, new PaperBook("Book 1"));
        service.borrowBook(member, new PaperBook("Book 2"));
        service.borrowBook(member, new PaperBook("Book 3"));

        BorrowingBookResult result =
                service.borrowBook(member, new PaperBook("Book 4"));

        assertFalse(result.isSuccess());
        assertEquals(3, member.borrowedBooksCount());
    }

    @Test
    void testSuccessfulReturn() {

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
    void testReturnUnborrowedBook() {

        Member member = new Member("Alice", service);
        Book book = new PaperBook("Dune");

        BorrowingBookResult result =
                service.returnBook(member, book);

        assertFalse(result.isSuccess());
        assertEquals("Member has not borrowed this book.",
                result.getMessage());
    }

    @Test
    void testNullBook() {

        Member member = new Member("Alice", service);

        BorrowingBookResult result =
                service.borrowBook(member, null);

        assertFalse(result.isSuccess());
        assertEquals("Member or book cannot be null.",
                result.getMessage());
    }
}
