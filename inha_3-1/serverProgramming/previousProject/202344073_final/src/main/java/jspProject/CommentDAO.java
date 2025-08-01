package jspProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CommentDAO {
	private Connection conn;
	PreparedStatement pstmt;
	ResultSet rs;
	
	public CommentDAO() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(DB.URL, DB.dbID, DB.dbPW);
		}
		catch (SQLException e) {
			System.err.println("Failed to connect to the database. Check URL, username, or password.");
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			System.err.println("MySQL JDBC Driver not found.");
			e.printStackTrace();
		}
	}
	public int setUserInfo(String userID, String userPW, boolean isNewsman){
		String sql = DB.SET_USER_INFO;
		int result=0;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, userID);
			pstmt.setString(2, userPW);
			pstmt.setBoolean(3, isNewsman);
			result = pstmt.executeUpdate();
			
		} catch(Exception e) {
			e.printStackTrace();
			return result;
		}
		
		return result;
	}
	
	public ArrayList<CommentDTO> GetCommentsByCatetoryID(int articleID){
		ArrayList<CommentDTO> comments = new ArrayList<>();
		String sql = DB.GET_COMMENT_SORTED_BY_ARTICLEID;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, articleID);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				CommentDTO comment = new CommentDTO(
						rs.getInt(1),
						rs.getInt(2),
						rs.getString(3),
						rs.getString(4),
						rs.getDate(5)
						);
				comments.add(comment);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return comments;
	}
	
	public int SetComments(int article_id, String user_id, String content){
		String sql = DB.SET_COMMENT;
		int result = 0;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, article_id);
			pstmt.setString(2, user_id);
			pstmt.setString(3, content);
			result = pstmt.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
}
