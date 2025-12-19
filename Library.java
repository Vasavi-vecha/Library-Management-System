import java.util.*;

public class Library {

    HashMap<Integer, Book> books = new HashMap<>();
    HashMap<Integer, Member> members = new HashMap<>();
    HashMap<Integer, Integer> issuedBooks = new HashMap<>();

    // Add Book
    public void addBook(int id, String title, String author) {
        if (books.containsKey(id)) {
            System.out.println("Book ID already exists.");
            return;
        }
        books.put(id, new Book(id, title, author));
        System.out.println("Book added successfully.");
    }

    // Register Member
    public void addMember(int id, String name) {
        if (members.containsKey(id)) {
            System.out.println("Member ID already exists.");
            return;
        }
        members.put(id, new Member(id, name));
        System.out.println("Member registered successfully.");
    }

    // Issue Book
    public void issueBook(int bookId, int memberId) {
        if (!books.containsKey(bookId) || !members.containsKey(memberId)) {
            System.out.println("Invalid book or member ID.");
            return;
        }

        Book book = books.get(bookId);
        if (book.isIssued) {
            System.out.println("Book is already issued.");
            return;
        }

        book.isIssued = true;
        issuedBooks.put(bookId, memberId);
        System.out.println("Book issued successfully.");
    }

    // Return Book
    public void returnBook(int bookId) {
        if (!issuedBooks.containsKey(bookId)) {
            System.out.println("Book was not issued.");
            return;
        }

        books.get(bookId).isIssued = false;
        issuedBooks.remove(bookId);
        System.out.println("Book returned successfully.");
    }

    // Display All Books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books.values()) {
            System.out.println(book.bookId + " | " + book.title +
                    " | " + book.author +
                    " | Issued: " + book.isIssued);
        }
    }
}
