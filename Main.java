import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            // 1️⃣ Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Connect to MySQL with auto-commit enabled
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/contact_db", "root", "root123"
            );
            conn.setAutoCommit(true); // ✅ ensure changes are saved immediately

            Scanner sc = new Scanner(System.in);
            ContactManager manager = new ContactManager(conn);
            int choice = 0;

            do {
                System.out.println("\n====== Contact Management System ======");
                System.out.println("1. Add Contact");
                System.out.println("2. View All Contacts");
                System.out.println("3. Search Contact");
                System.out.println("4. Update Contact");
                System.out.println("5. Delete Contact");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                try {
                    choice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    switch (choice) {
                        case 1:
                            System.out.print("Enter name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter phone: ");
                            String phone = sc.nextLine();
                            System.out.print("Enter email: ");
                            String email = sc.nextLine();
                            manager.addContact(name, phone, email);
                            break;

                        case 2:
                            manager.viewAllContacts();
                            break;

                        case 3:
                            System.out.print("Enter name to search: ");
                            name = sc.nextLine();
                            manager.searchContact(name);
                            break;

                        case 4:
                            System.out.print("Enter contact ID to update: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter new phone: ");
                            phone = sc.nextLine();
                            System.out.print("Enter new email: ");
                            email = sc.nextLine();
                            manager.updateContact(id, phone, email);
                            break;

                        case 5:
                            System.out.print("Enter contact ID to delete: ");
                            id = sc.nextInt();
                            sc.nextLine();
                            manager.deleteContact(id);
                            break;

                        case 6:
                            System.out.println("👋 Exiting...");
                            break;

                        default:
                            System.out.println("⚠️ Invalid choice! Enter 1–6.");
                    }
                } catch (Exception e) {
                    System.out.println("⚠️ Invalid input! " + e.getMessage());
                    sc.nextLine();
                }

            } while (choice != 6);

            sc.close();
            conn.close();
            System.out.println("✅ Connection closed. Program ended.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
