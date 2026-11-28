
package lab5;

public class LibrarianController {

    private Library library;
    private BorrowingService borrowingService;

    // Part 8: Factory objects
    private BookFactory paperBookFactory;
    private BookFactory eBookFactory;
    private BookFactory audioBookFactory;

    public LibrarianController() {
        this.library = new Library();
        this.borrowingService = BorrowingService.getInstance();

        // Initialize the factories
        this.paperBookFactory = new PaperBookFactory();
        this.eBookFactory = new EBookFactory();
        this.audioBookFactory = new AudioBookFactory();
    }

    public Library getLibrary() {
        return library;
    }

    public BorrowingService getBorrowingService() {
        return borrowingService;
    }

    public void showBooks() {
        library.showBooks();
    }

    public void showMembers() {
        library.showMembers();
    }

    // Original method - keeps old code working
    public void addBook(String title) {
        addBook(paperBookFactory, title);
    }

    // Generic method for all book types
    public void addBook(Book book) {
        library.addBook(book);
    }

    // Part 8: Factory Method
    public void addBook(BookFactory factory, String title) {

        if (factory == null || title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Invalid factory or book title.");
        }

        library.addBook(factory.createBook(title));
    }

    public void addPaperBook(String title) {
        addBook(paperBookFactory, title);
    }

    public void addEBook(String title) {
        addBook(eBookFactory, title);
    }

    public void addAudioBook(String title) {
        addBook(audioBookFactory, title);
    }

    public void addMember(String name) {
        library.addMember(new Member(name, borrowingService));
    }

    public void removeBook(String title) {
        library.removeBook(title);
    }

    public void removeMember(String name) {
        library.removeMember(name);
    }

    public void showMember(String name) {
        Member member = library.findMemberByName(name);

        if (member != null)
            System.out.println(member);
        else
            System.out.println("Member " + name + " not found.");
    }

    public void showBook(String title) {
        Book book = library.findBookByTitle(title);

        if (book != null)
            System.out.println(book);
        else
            System.out.println("Book " + title + " not found.");
    }

    public void showMemberBooks(String name) {
        Member member = library.findMemberByName(name);

        if (member != null)
            member.listBorrowedBooks();
        else
            System.out.println("Member " + name + " not found.");
    }

    public void borrowBookByMember(String title, String name) {
        Member member = library.findMemberByName(name);
        Book book = library.findBookByTitle(title);

        if (book != null && member != null)
            member.borrowBook(book);
        else
            System.out.println("Either book " + title
                    + " or member " + name + " not found.");
    }

    public void returnBookByMember(String title, String name) {
        Member member = library.findMemberByName(name);
        Book book = library.findBookByTitle(title);

        if (book != null && member != null)
            member.returnBook(book);
        else
            System.out.println("Either book " + title
                    + " or member " + name + " not found.");
    }
}
