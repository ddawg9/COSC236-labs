
package lab5;

public class BorrowingService implements BorrowingServiceAPI {

    private static final BorrowingService instance =
            new BorrowingService();

    private int borrowingLimit;

    private BorrowingService() {
        borrowingLimit = 3;
    }

    public static BorrowingService getInstance() {
        return instance;
    }

    @Override
    public BorrowingBookResult borrowBook(Member member, Book book) {

        if (member == null || book == null) {
            return new BorrowingBookResult(false,
                    "Member or book cannot be null.");
        }

        if (member.hasBorrowedBook(book)) {
            return new BorrowingBookResult(false,
                    "Member has already borrowed this book.");
        }

        if (!book.getIsAvailable()) {
            return new BorrowingBookResult(false,
                    "Book is unavailable.");
        }

        if (member.borrowedBooksCount() >= borrowingLimit) {
            return new BorrowingBookResult(false,
                    "Borrowing limit of 3 books reached.");
        }

        member.addBorrowedBook(book);
        book.setIsAvailable(false);

        return new BorrowingBookResult(true,
                "Book borrowed successfully.");
    }

    @Override
    public BorrowingBookResult returnBook(Member member, Book book) {

        if (member == null || book == null) {
            return new BorrowingBookResult(false,
                    "Member or book cannot be null.");
        }

        if (!member.hasBorrowedBook(book)) {
            return new BorrowingBookResult(false,
                    "Member has not borrowed this book.");
        }

        member.removeBorrowedBook(book);
        book.setIsAvailable(true);

        return new BorrowingBookResult(true,
                "Book returned successfully.");
    }
}
