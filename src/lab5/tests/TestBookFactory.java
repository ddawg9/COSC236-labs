package lab5.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import lab5.*;

public class TestBookFactory {

    @Test
    void testPaperBookFactory() {

        BookFactory factory = new PaperBookFactory();

        Book book = factory.createBook("Dune");

        assertNotNull(book);
        assertTrue(book instanceof PaperBook);
        assertEquals("Dune", book.getTitle());
    }

    @Test
    void testEBookFactory() {

        BookFactory factory = new EBookFactory();

        Book book = factory.createBook("Harry Potter");

        assertNotNull(book);
        assertTrue(book instanceof EBook);
        assertEquals("Harry Potter", book.getTitle());
    }

    @Test
    void testAudioBookFactory() {

        BookFactory factory = new AudioBookFactory();

        Book book = factory.createBook("The Hobbit");

        assertNotNull(book);
        assertTrue(book instanceof AudioBook);
        assertEquals("The Hobbit", book.getTitle());
    }

    @Test
    void testAddBookUsingFactory() {

        LibrarianController librarian =
                new LibrarianController();

        librarian.addBook(
                new PaperBookFactory(), "Dune");

        librarian.addBook(
                new EBookFactory(), "Harry Potter");

        librarian.addBook(
                new AudioBookFactory(), "The Hobbit");

        assertTrue(
                librarian.getLibrary()
                .findBookByTitle("Dune") instanceof PaperBook);

        assertTrue(
                librarian.getLibrary()
                .findBookByTitle("Harry Potter") instanceof EBook);

        assertTrue(
                librarian.getLibrary()
                .findBookByTitle("The Hobbit") instanceof AudioBook);
    }

    @Test
    void testInvalidFactory() {

        LibrarianController librarian =
                new LibrarianController();

        assertThrows(IllegalArgumentException.class, () -> {
            librarian.addBook(null, "Dune");
        });
    }

    @Test
    void testInvalidTitle() {

        LibrarianController librarian =
                new LibrarianController();

        assertThrows(IllegalArgumentException.class, () -> {
            librarian.addBook(new PaperBookFactory(), "");
        });
    }
}
