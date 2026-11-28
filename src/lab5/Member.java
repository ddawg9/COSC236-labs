
package lab5;

import java.util.ArrayList;
import java.util.Iterator;

public class Member {

    private String name;
    private ArrayList<Book> borrowedBooks;
    private BorrowingService borrowingService;

    public Member(String name, BorrowingService service) {
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.borrowingService = service;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BorrowingService getBorrowingService() {
        return borrowingService;
    }

    public ArrayList<PaperBook> getBorrowedBooks() {
        ArrayList<PaperBook> paperBooks = new ArrayList<>();

        for (Book book : borrowedBooks) {
            if (book instanceof PaperBook) {
                paperBooks.add((PaperBook) book);
            }
        }

        return paperBooks;
    }

    public boolean hasBorrowedBook(Book book) {
        return borrowedBooks.contains(book);
    }

    public void addBorrowedBook(Book book) {
        borrowedBooks.add(book);
    }

    public void removeBorrowedBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return "Member: " + name;
    }

    public void borrowBook(Book book) {
        BorrowingBookResult result =
                borrowingService.borrowBook(this, book);

        System.out.println("Success: " + result.isSuccess()
                + ": " + result.getMessage());
    }

    public void returnBook(Book book) {
        BorrowingBookResult result =
                borrowingService.returnBook(this, book);

        System.out.println("Success: " + result.isSuccess()
                + ": " + result.getMessage());
    }

    public void listBorrowedBooks() {
        for (Book book : borrowedBooks) {
            System.out.println(book);
        }
    }

    public int borrowedBooksCount() {
        return borrowedBooks.size();
    }

    public void returnAllBooks() {
        Iterator<Book> iterator = borrowedBooks.iterator();

        while (iterator.hasNext()) {
            Book book = iterator.next();
            book.setIsAvailable(true);
        }

        borrowedBooks.clear();
    }
}
