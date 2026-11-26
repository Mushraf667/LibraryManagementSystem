import java.util.*;
public class Library extends LibraryOperations {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryMember> members = new ArrayList<>();
    private HashMap<Integer, Book> bookMap = new HashMap<>();
    private LinkedHashMap<Integer, IssueRecord> records =new LinkedHashMap<>();
    private HashSet<Integer> issuedBooks = new HashSet<>();
    private int issueId = 1;
    @Override
    public void addBook(Book book) {
        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID Already Exists!");
            return;
        }
        if (book.getAvailableCopies() < 0) {
            System.out.println("Invalid Copies!");
            return;
        }
        books.add(book);
        bookMap.put(book.getBookId(), book);
        System.out.println("Book Added Successfully!");
    }
    @Override
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }
        System.out.println("ID\tName\tAuthor\tCategory\tCopies");
        for (Book b : books) {
            b.displayBook();
        }
        System.out.println("Total Books: " + books.size());
        System.out.println("Unavailable Books:");
        for (Book b : books) {
            if (b.getAvailableCopies() == 0) {
                System.out.println(b.getBookName());
            }
        }
    }
    public void addMember(LibraryMember member) {
        for (LibraryMember m : members) {
            if (m.getMemberId() == member.getMemberId()) {
                System.out.println("Member ID Already Exists!");
                return;
            }
        }
        members.add(member);
        System.out.println("Member Registered Successfully!");
    }
    public void displayMembers() {
        if (members.isEmpty()) {
            System.out.println("No Members Available!");
            return;
        }
        for (LibraryMember m : members) {
            m.displayMemberDetails();
            System.out.println("--------------------");
        }
    }
    public void searchMember(int id) {
        for (LibraryMember m : members) {
            if (m.getMemberId() == id) {
                m.displayMemberDetails();
                return;
            }
        }
        System.out.println("Member Not Found!");
    }
    public void searchBook(int id) {
        if (bookMap.containsKey(id)) {
            bookMap.get(id).displayBook();
        } else {
            System.out.println("Book Not Found!");
        }
    }
    private LibraryMember findMember(int id) {
        for (LibraryMember m : members) {
            if (m.getMemberId() == id) {
                return m;
            }
        }
        return null;
    }
    @Override
    public void issueBook(int bookId, int memberId) {
        Book book = bookMap.get(bookId);
        LibraryMember member = findMember(memberId);
        if (member == null) {
            System.out.println("Member Not Found!");
            return;
        }
        if (book == null) {
            System.out.println("Book Not Found!");
            return;
        }
        if (book.getAvailableCopies() <= 0) {
            System.out.println("No Copies Available!");
            return;
        }
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        IssueRecord record = new IssueRecord(issueId++, bookId, memberId);
        records.put(record.getIssueId(), record);
        issuedBooks.add(bookId);
        System.out.println("Book Issued Successfully!");
        System.out.println("Member: " + member.getMemberName());
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }
    @Override
    public void returnBook(int bookId, int memberId) {
        for (IssueRecord r : records.values()) {
            if (r.getBookId() == bookId &&
                r.getMemberId() == memberId &&
                r.isActive()) {
                r.returnBook();
                Book book = bookMap.get(bookId);
                book.setAvailableCopies(book.getAvailableCopies() + 1);
                boolean stillIssued = false;
                for (IssueRecord record : records.values()) {
                    if (record.getBookId() == bookId &&
                        record.isActive()) {
                        stillIssued = true;
                        break;
                    }
                }
                if (!stillIssued) {
                    issuedBooks.remove(bookId);
                }
                System.out.println("Book Returned Successfully!");
                System.out.println("Available Copies: " + book.getAvailableCopies());
                return;
            }
        }
        System.out.println("No Active Issue Record Found!");
    }
    public void displayIssuedBooks() {
        boolean found = false;
        for (IssueRecord r : records.values()) {
            if (r.isActive()) {
                System.out.println("Member ID: " + r.getMemberId());
                System.out.println("Book ID: " + r.getBookId());
                System.out.println("Book Name: " +    bookMap.get(r.getBookId()).getBookName());
                System.out.println("Status: Issued");
                System.out.println("--------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No Active Issued Books!");
        }
    }
    public void libraryReport() {
        int totalCopies = 0;
        int unavailable = 0;
        int activeIssues = 0;
        for (Book b : books) {
            totalCopies += b.getAvailableCopies();
            if (b.getAvailableCopies() == 0) {
                unavailable++;
            }
        }
        for (IssueRecord r : records.values()) {
            if (r.isActive()) {
                activeIssues++;
            }
        }
        System.out.println("===== LIBRARY REPORT =====");
        System.out.println("Total Books: " + books.size());
        System.out.println("Total Members: " + members.size());
        System.out.println("Active Issue Records: " + activeIssues);
        System.out.println("Available Copies: " + totalCopies);
        System.out.println("Unavailable Books: " + unavailable);
        System.out.println("Unique Issued Book IDs: " + issuedBooks.size());
    }
}