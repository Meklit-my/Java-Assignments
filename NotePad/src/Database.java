import java.sql.*;
import java.util.*;

public class Database {

    private static Connection connection;

    public static void connect() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:notepad.db");
            connection.createStatement().execute(
                    "CREATE TABLE IF NOT EXISTS notes (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                            "title TEXT, body TEXT)"
            );
        } catch (Exception e) {
            System.out.println("DB Error: " + e.getMessage());
        }
    }

    public static void saveNote(String title, String body) throws SQLException {
        PreparedStatement s = connection.prepareStatement("INSERT INTO notes(title,body) VALUES(?,?)");
        s.setString(1, title);
        s.setString(2, body);
        s.executeUpdate();
    }

    public static void updateNote(int id, String title, String body) throws SQLException {
        PreparedStatement s = connection.prepareStatement("UPDATE notes SET title=?, body=? WHERE id=?");
        s.setString(1, title);
        s.setString(2, body);
        s.setInt(3, id);
        s.executeUpdate();
    }

    public static void deleteNote(int id) throws SQLException {
        PreparedStatement s = connection.prepareStatement("DELETE FROM notes WHERE id=?");
        s.setInt(1, id);
        s.executeUpdate();
    }

    public static List<String[]> getNotes(String search) throws SQLException {
        List<String[]> list = new ArrayList<>();
        PreparedStatement s = connection.prepareStatement(
                "SELECT id, title, body FROM notes WHERE title LIKE ?"
        );
        s.setString(1, "%" + search + "%");
        ResultSet rs = s.executeQuery();
        while (rs.next())
            list.add(new String[]{rs.getString("id"), rs.getString("title"), rs.getString("body")});
        return list;
    }
}