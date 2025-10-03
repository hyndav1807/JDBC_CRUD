import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private Connection getConnection() throws SQLException, ClassNotFoundException {
        String url = "jdbc:mysql://localhost:3306/TestDB"; // your DB name
        String user = "root";                              // your DB user
        String password = "Krishna@1807";                 // your DB password

        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, password);
    }

    // CREATE
    public void addUser(String name, String email) {
        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " user(s) added.");

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // READ - Get all users
    public List<String> getAllUsers() {
        List<String> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String user = "ID: " + rs.getInt("id") +
                              ", Name: " + rs.getString("name") +
                              ", Email: " + rs.getString("email");
                users.add(user);
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return users;
    }

    // UPDATE
    public void updateUserEmail(int id, String newEmail) {
        String sql = "UPDATE users SET email = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newEmail);
            pstmt.setInt(2, id);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " user(s) updated.");

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " user(s) deleted.");

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
