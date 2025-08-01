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

public class BoardDAO {
	private Connection conn;

    // DB 연결
    public BoardDAO() {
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
    
    public List<Board> getAllPosts() {
        List<Board> list = new ArrayList<>();
        String query = "SELECT id, title, author, content, created_at, file_path FROM board";

        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
            	boolean hasFile = (rs.getString("file_path") != null && !rs.getString("file_path").isEmpty());
                Board post = new Board(
                		rs.getInt("id"), 
                		rs.getString("title"), 
                		rs.getString("author"),
                		rs.getString("content"),
                		rs.getTimestamp("created_at"), 
                		hasFile
            		);
                
                list.add(post);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public Board getPostById(int postId) {
        String query = "SELECT * FROM board WHERE id = ?";
        Board post = null;
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, postId); 
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) { 
                    post = new Board(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("content"),
                        rs.getTimestamp("created_at"),
                        rs.getString("file_path")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return post;
    }
    
    public boolean insertPost(String title, String content, String author, String filePath) {
        String query = "INSERT INTO board (title, content, author, created_at, file_path) VALUES (?, ?, ?, NOW(), ?)";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, title);
            stmt.setString(2, content);
            stmt.setString(3, author);
            stmt.setString(4, filePath);
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0; // 성공하면 true 반환
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deletePost(int id) {
        String query = "delete from board where id = ?;";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0; // 성공하면 true 반환
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updatePost(int postId, String title, String content, String filePaths) {
        String query = "update board set title = ?, content = ?, file_path = ? where id = ?;";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, title);
            stmt.setString(2, content);
            stmt.setString(3, filePaths);
            stmt.setInt(4, postId);
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0; // 성공하면 true 반환
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
