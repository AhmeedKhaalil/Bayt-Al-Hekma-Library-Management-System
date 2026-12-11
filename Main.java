package Library;
import java.util.Scanner;
public class Main {
    static Scanner input = new Scanner(System.in);
    static Library library = new Library();
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            if (input.hasNextInt()) {
                int number = input.nextInt();
                input.nextLine();
                return number;
            } else {
                System.out.println("Please enter a valid number");
                input.next();
            }
        }
    }
    public static void showMenu() {
        System.out.println("\n===== BAYT AL HEKMA LIBRARY =====");
        System.out.println("1. Add Item");
        System.out.println("2. Register Member");
        System.out.println("3. Display Items");
        System.out.println("4. Display Members");
        System.out.println("5. Borrow Item");
        System.out.println("6. Return Item");
        System.out.println("0. Exit");
    }
    public static void addItem() {
        System.out.println("\n1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
        int choice = readInt("Choose item type: ");
        int id = readInt("Enter ID: ");
        if (id <= 0) {
            System.out.println("ID must be positive");
            return;
        }
        System.out.print("Enter Title: ");
        String title = input.nextLine();
        if (title.trim().isEmpty()) {
            System.out.println("Title cannot be empty");
            return;
        }
        LibraryItem item = null;
        switch (choice) {
            case 1:
                System.out.print("Enter Author: ");
                String author = input.nextLine();
                if (author.trim().isEmpty()) {
                    System.out.println("Author cannot be empty");
                    return;
                }
                item = new Book(id, title, author);
                break;
            case 2:
                int issue = readInt("Enter Issue Number: ");
                if (issue <= 0) {
                    System.out.println("Invalid Issue Number");
                    return;
                }
                item = new Magazine(id, title, issue);
                break;
            case 3:
                int duration = readInt("Enter Duration: ");
                if (duration <= 0) {
                    System.out.println("Invalid Duration");
                    return;
                }
                item = new DVD(id, title, duration);
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }
        library.addItem(item);
    }
    public static void registerMember() {
        System.out.println("\n1. Student");
        System.out.println("2. Teacher");
        int choice = readInt("Choose member type: ");
        int id = readInt("Enter Member ID: ");
        if (id <= 0) {
            System.out.println("ID must be positive");
            return;
        }
        System.out.print("Enter Name: ");
        String name = input.nextLine();
        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty");
            return;
        }
        Member member = null;
        switch (choice) {
            case 1:
                int grade = readInt("Enter Grade (1-12): ");
                if (grade < 1 || grade > 12) {
                    System.out.println("Invalid Grade");
                    return;
                }
                member = new Student(id, name, grade);
                break;
            case 2:
                System.out.print("Enter Department: ");
                String department = input.nextLine();
                if (department.trim().isEmpty()) {
                    System.out.println("Department cannot be empty");
                    return;
                }
                member = new Teacher(id, name, department);
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }
        library.registerMember(member);
    }
    public static void displayItems() {
        library.displayItems();
    }
    public static void displayMembers() {
        library.displayMembers();
    }
    public static void borrowItem() {
        int memberId = readInt("Enter Member ID: ");
        int itemId = readInt("Enter Item ID: ");
        library.borrowItem(memberId, itemId);
    }
    public static void returnItem() {
        int memberId = readInt("Enter Member ID: ");
        int itemId = readInt("Enter Item ID: ");
        int daysLate = readInt("Enter Late Days: ");
        double fee = library.returnItem(
                memberId, itemId, daysLate
        );
        if (fee >= 0) {
            System.out.printf("Late Fee: EGP %.2f%n", fee);
        }
    }
    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    registerMember();
                    break;
                case 3:
                    displayItems();
                    break;
                case 4:
                    displayMembers();
                    break;
                case 5:
                    borrowItem();
                    break;
                case 6:
                    returnItem();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid menu choice");
            }
        } while (choice != 0);
    }
}
