package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import lab5.*;

import org.junit.jupiter.api.Test;

class TestOtherBooks {

    @Test
    void testEBook() {
        Member member = new Member("Alice", BorrowingService.getInstance());
        EBook book = new EBook("Java Programming");

        member.borrowBook(book);

        assertEquals(1, member.borrowedBooksCount());
        assertFalse(book.getIsAvailable());

        member.returnBook(book);

        assertEquals(0, member.borrowedBooksCount());
        assertTrue(book.getIsAvailable());
    }

    @Test
    void testAudioBook() {
        Member member = new Member("Bob", BorrowingService.getInstance());
        AudioBook book = new AudioBook("Learning Java");

        member.borrowBook(book);

        assertEquals(1, member.borrowedBooksCount());
        assertFalse(book.getIsAvailable());

        member.returnBook(book);

        assertEquals(0, member.borrowedBooksCount());
        assertTrue(book.getIsAvailable());
    }
}
