import java.sql.*;
import java.util.Scanner;

public class ContactManager {
    private Connection conn;

    public ContactManager(Connection conn) {
        this.conn = conn;
    }

    // Add contact
    public void addContact(String name, String phone, String email) throws SQLException {
        String sql = "INSERT INTO contacts(name, phone, email) VALUES(?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, name);
        ps.setString(2, phone);
        ps.setString(3, email);
        int rows = ps.executeUpdate();
        if (rows > 0) {
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                System.out.println("✅ Contact added successfully! (ID: " + id + ")");
            }
        }
    }

    // View all contacts
    public void viewAllContacts() throws SQLException {
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM contacts ORDER BY name ASC");
        System.out.println("\n--- All Contacts ---");
        boolean found = false;
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("name") +
                    " | Phone: " + rs.getString("phone") +
                    " | Email: " + rs.getString("email"));
            found = true;
        }
        if (!found) System.out.println("📭 No contacts found!");
    }

    // Search contact by name
    public void searchContact(String name) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM contacts WHERE name LIKE ?");
        ps.setString(1, "%" + name + "%");
        ResultSet rs = ps.executeQuery();
        boolean found = false;
        while (rs.next()) {
            System.out.println("🔍 Found: ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("name") +
                    " | Phone: " + rs.getString("phone") +
                    " | Email: " + rs.getString("email"));
            found = true;
        }
        if (!found) System.out.println("❌ Contact not found!");
    }

    // Update contact
    public void updateContact(int id, String newPhone, String newEmail) throws SQLException {
        String sql = "UPDATE contacts SET phone=?, email=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, newPhone);
        ps.setString(2, newEmail);
        ps.setInt(3, id);
        int rows = ps.executeUpdate();
        if (rows > 0) System.out.println("🔄 Contact updated successfully!");
        else System.out.println("❌ Contact ID not found!");
    }

    // Delete contact
    public void deleteContact(int id) throws SQLException {
        String sql = "DELETE FROM contacts WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        if (rows > 0) System.out.println("🗑️ Contact deleted successfully!");
        else System.out.println("❌ Contact ID not found!");
    }
}
