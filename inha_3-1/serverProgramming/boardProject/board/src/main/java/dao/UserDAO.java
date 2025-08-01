package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import boardProject.Board;
import boardProject.User;

public class UserDAO {
	private Connection conn;

    // DB 연결
    public UserDAO() {
        try {
            String url = "jdbc:mariadb://localhost:3306/board";
            String user = "root";
            String password = "root";
            Class.forName("org.mariadb.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String query = "SELECT id, username, password FROM user";

        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                User user = new User(rs.getString("id"), rs.getString("username"), rs.getString("password"));
                
                list.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public boolean insertUser(String id, String pw, String name) {
        String query = "INSERT INTO user (id, username, password) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, id);
            stmt.setString(2, name);
            stmt.setString(3, pw);
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0; // 성공하면 true 반환
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
