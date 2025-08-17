package yo;
import java.util.ArrayList;
import java.util.Scanner;

class Member {
    String name;
    ArrayList<String> borrowedBooks;
    Member(String name) {
        this.name = name;
        borrowedBooks = new ArrayList<>();}
    void borrowBook(String bookTitle) {
        if (!borrowedBooks.contains(bookTitle)) {
            borrowedBooks.add(bookTitle);
            System.out.println(name + " borrowed: " + bookTitle);
        } else {
            System.out.println(name + " already borrowed: " + bookTitle);}}
    void returnBook(String bookTitle) {
        if (borrowedBooks.remove(bookTitle)) {
            System.out.println(name + " returned: " + bookTitle);
        } else {
            System.out.println(name + " did not borrow: " + bookTitle);
            }}
    void showBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println(name + " has no borrowed books.");
        } else {
            System.out.println(name + " has borrowed: " + borrowedBooks);
        }}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter member name: ");
        String name = sc.nextLine();
        Member m1 = new Member(name);
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Show Borrowed Books");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book title to borrow: ");
                    String borrowTitle = sc.nextLine();
                    m1.borrowBook(borrowTitle);
                    break;

                case 2:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    m1.returnBook(returnTitle);
                    break;

                case 3:
                    m1.showBorrowedBooks();
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}