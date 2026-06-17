import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Kitabon ka data save karne ke liye lists
        ArrayList<String> bookTitles = new ArrayList<>();
        ArrayList<String> bookAuthors = new ArrayList<>();
        
        int choice;

        do {
            // MAIN MENU SHOW KARNA
            System.out.println("\n------ WELCOME TO LIBRARY MANAGEMENT SYSTEM ------");
            System.out.println("1. Add a new book");
            System.out.println("2. Remove a book");
            System.out.println("3. Search a book");
            System.out.println("4. Display all books"); // Naya feature!
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1 - 5): ");
           
            choice = input.nextInt();
            input.nextLine(); // Buffer clear

            switch (choice) {
                
                case 1: // ---- ADD BOOK ----
                    System.out.println("\n------ Add a New Book ------");
                    System.out.print("Enter book title: ");
                    String title = input.nextLine();
                    
                    System.out.print("Enter Author name: ");
                    String author = input.nextLine();

                    bookTitles.add(title);
                    bookAuthors.add(author);
                    System.out.println("-> Book Successfully Added!");
                    break;
                    
                case 2: // ---- REMOVE BOOK ----
                    System.out.println("\n------ Remove a Book ------");
                    if (bookTitles.isEmpty()) {
                        System.out.println("-> Library is empty! Please add a book first.");
                    } else {
                        System.out.print("Enter the book title to remove: ");
                        String removeTitle = input.nextLine();
                        
                        boolean removed = false;
                        for (int i = 0; i < bookTitles.size(); i++) {
                            if (bookTitles.get(i).equalsIgnoreCase(removeTitle)) {
                                bookTitles.remove(i);
                                bookAuthors.remove(i);
                                System.out.println("-> Book successfully removed!");
                                removed = true;
                                break; 
                            }
                        }
                        if (!removed) {
                            System.out.println("-> Wrong title! Book not found.");
                        }
                    }
                    break;
                    
                case 4: // ---- DISPLAY ALL BOOKS ----
                    System.out.println("\n------ Total Books in Library ------");
                    if (bookTitles.isEmpty()) {
                        System.out.println("-> No books available right now.");
                    } else {
                        // Loop jo saari kitabon ko line se print karega
                        for (int i = 0; i < bookTitles.size(); i++) {
                            System.out.println((i + 1) + ". Title: " + bookTitles.get(i) + " | Author: " + bookAuthors.get(i));
                        }
                    }
                    break;

                case 3: // ---- SEARCH BOOK ----
                    System.out.println("\n------ Search a Book ------");
                    if (bookTitles.isEmpty()) {
                        System.out.println("-> Library is empty! Please add a book first.");
                    } else {
                        System.out.print("Enter the book title to search: ");
                        String searchTitle = input.nextLine();
                        
                        boolean found = false;
                        for (int i = 0; i < bookTitles.size(); i++) {
                            if (bookTitles.get(i).equalsIgnoreCase(searchTitle)) {
                                System.out.println("-> Book Found!");
                                System.out.println("Title: " + bookTitles.get(i));
                                System.out.println("Author: " + bookAuthors.get(i));
                                found = true;
                                break; 
                            }
                        }
                        if (found == false) {
                            System.out.println("-> Sorry, book not found.");
                        }
                    }
                    break;
                    
                case 5: // ---- EXIT ----
                    System.out.println("\nSystem off... Khuda Hafiz!");
                    break;
                    
                default: // ---- INVALID INPUT ----
                    System.out.println("\nWrong choice! Choose between 1 and 5.");
            }
            
        } while (choice != 5); // Loop ab 5 par break hoga
    }
}