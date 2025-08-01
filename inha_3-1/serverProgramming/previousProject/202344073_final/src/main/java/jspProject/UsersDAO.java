package jspProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UsersDAO {
	private Connection conn;
	PreparedStatement pstmt;
	ResultSet rs;
	
	public UsersDAO() {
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
	public int SetUserInfo(String userID, String userPW, boolean isNewsman){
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
	
	public ArrayList<UsersDTO> GetUserInfo(){
		ArrayList<UsersDTO> users = new ArrayList<>();
		String sql = DB.GET_USER_INFO;
		try {
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				UsersDTO user = new UsersDTO(
						rs.getString(1),
						rs.getString(2),
						rs.getBoolean(3)
						);
				users.add(user);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return users;
	}
	
	public int ChangePW(String user_pw, String user_id) {
		int result = 0;
		String sql = DB.CHANGE_USER_PW;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, user_pw);
			pstmt.setString(2, user_id);
			result = pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return result;
	}
	
	public UsersDTO getUserbyID(String userID) {
		String sql = DB.GET_USER_INFO_BY_ID;
		UsersDTO user = null;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, userID);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				user = new UsersDTO(
						rs.getString(1),
						rs.getString(2),
						rs.getBoolean(3)
					);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return user;
	}
}
