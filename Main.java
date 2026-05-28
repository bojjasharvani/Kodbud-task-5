import java.util.ArrayList;
import java.util.Scanner;

class Book {

    String title;

    Book(String title) {
        this.title = title;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();

                    books.add(new Book(title));

                    System.out.println("Book Added Successfully.");
                    break;

                case 2:

                    System.out.println("\nBooks in Library:");

                    if(books.isEmpty()) {
                        System.out.println("No books available.");
                    }

                    else {

                        for(Book b : books) {
                            System.out.println("- " + b.title);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter book title to search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for(Book b : books) {

                        if(b.title.equalsIgnoreCase(search)) {

                            System.out.println("Book Found.");
                            found = true;
                            break;
                        }
                    }

                    if(!found) {
                        System.out.println("Book Not Found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter book title to remove: ");
                    String remove = sc.nextLine();

                    boolean removed = false;

                    for(Book b : books) {

                        if(b.title.equalsIgnoreCase(remove)) {

                            books.remove(b);

                            System.out.println("Book Removed Successfully.");

                            removed = true;
                            break;
                        }
                    }

                    if(!removed) {
                        System.out.println("Book Not Found.");
                    }

                    break;

                case 5:
                    System.out.println("Exiting Library System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while(choice != 5);

        sc.close();
    }
}
