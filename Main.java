import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        int choice;
        int memberId = 1001;
        do {
            System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1 Add Book");
            System.out.println("2 Display All Books");
            System.out.println("3 Search Book");
            System.out.println("4 Register Student");
            System.out.println("5 Register Faculty");
            System.out.println("6 Display All Members");
            System.out.println("7 Search Member");
            System.out.println("8 Issue Book");
            System.out.println("9 Return Book");
            System.out.println("10 Display Issued Books");
            System.out.println("11 Generate Library Report");
            System.out.println("12 Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Name: ");
                    String bookName = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();
                    sc.nextLine();
                    if (copies < 0) {
                        System.out.println("Invalid Copies!");
                        break;
                    }
                    Book book = new Book(bookId, bookName, author,
                            category, copies);

                    lib.addBook(book);
                    break;
                case 2:
                    lib.displayBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();
                    lib.searchBook(bookId);
                    break;
                case 4:
                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String studentContact = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();
                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    Student student = new Student(memberId++, studentName,
                            studentContact, department, year);
                    lib.addMember(student);
                    System.out.println("Member ID: " + student.getMemberId());
                    break;
                case 5:
                    System.out.print("Enter Faculty Name: ");
                    String facultyName = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String facultyContact = sc.nextLine();
                    System.out.print("Enter Department: ");
                    department = sc.nextLine();
                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();
                    Faculty faculty = new Faculty(memberId++, facultyName,
                            facultyContact, department, designation);
                    lib.addMember(faculty);
                    System.out.println("Member ID: " + faculty.getMemberId());
                    break;
                case 6:
                    lib.displayMembers();
                    break;
                case 7:
                    System.out.print("Enter Member ID: ");
                    int searchId = sc.nextInt();
                    lib.searchMember(searchId);
                    break;
                case 8:
                    System.out.print("Enter Member ID: ");
                    int issueMember = sc.nextInt();
                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();
                    lib.issueBook(bookId, issueMember);
                    break;
                case 9:
                    System.out.print("Enter Member ID: ");
                    int returnMember = sc.nextInt();
                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();
                    lib.returnBook(bookId, returnMember);
                    break;
                case 10:
                    lib.displayIssuedBooks();
                    break;
                case 11:
                    lib.libraryReport();
                    break;
                case 12:
                    System.out.println("Thank You");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 12);
        sc.close();
    }
}