package jspProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;



public class ArticleDAO {
	
	private Connection conn;
	PreparedStatement pstmt;
	
	public ArticleDAO() {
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

	public ArrayList<ArticleDTO> getArticlesBySql(String sql){
		ArrayList<ArticleDTO> articles = new ArrayList<>();
		Statement stmt;
		
		try {
			stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while(rs.next()) {
				ArticleDTO article = new ArticleDTO(
						rs.getInt("article_id"),
						rs.getString("title"),
						rs.getString("image_path"),
						rs.getString("content"),
						rs.getInt("category_id"),
						rs.getDate("publication_date"),
						rs.getString("view_count"),
						rs.getString("user_id")
					);
				articles.add(article);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return articles;
	}
	
	public ArrayList<ArticleDTO> getAllArticles(){
		String sql = DB.GET_ALL_ARTICLES;
		return getArticlesBySql(sql);
	}
	
	public ArrayList<ArticleDTO> getArticlesSortedByDate(){
		String sql = DB.GET_ARTICLES_SORTED_BY_DATE;
		return getArticlesBySql(sql);
	}
	public ArrayList<ArticleDTO> getArticlesSortedByViewCount(){
		String sql = DB.GET_ARTICLES_SORTED_BY_VIEWCOUNT;
		return getArticlesBySql(sql);
	}
	public ArrayList<ArticleDTO> getArticlesByCategoryID(int categoryID) {
		ArrayList<ArticleDTO> articles = new ArrayList<>();
		String sql = DB.GET_ARTICLES_BY_CATEGORYID;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, categoryID);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				ArticleDTO article = new ArticleDTO(
						rs.getInt("article_id"),
						rs.getString("title"),
						rs.getString("image_path"),
						rs.getString("content"),
						rs.getInt("category_id"),
						rs.getDate("publication_date"),
						rs.getString("view_count"),
						rs.getString("user_id")
					);
				articles.add(article);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return articles;
	}
	public ArrayList<ArticleDTO> getArticlesByArticleID(int articleID) {
		ArrayList<ArticleDTO> articles = new ArrayList<>();
		String sql = DB.GET_ARTICLES_BY_ARTICLEID;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, articleID);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				ArticleDTO article = new ArticleDTO(
						rs.getInt("article_id"),
						rs.getString("title"),
						rs.getString("image_path"),
						rs.getString("content"),
						rs.getInt("category_id"),
						rs.getDate("publication_date"),
						rs.getString("view_count"),
						rs.getString("user_id")
					);
				articles.add(article);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return articles;
	}
	public ArrayList<ArticleDTO> getArticlesSortedByCategoryIDdesc(int categoryID){
		ArrayList<ArticleDTO> articles = new ArrayList<>();
		String sql = DB.GET_ARTICLES_BY_CATEGORYID_DESC;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, categoryID);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				ArticleDTO article = new ArticleDTO(
						rs.getInt("article_id"),
						rs.getString("title"),
						rs.getString("image_path"),
						rs.getString("content"),
						rs.getInt("category_id"),
						rs.getDate("publication_date"),
						rs.getString("view_count"),
						rs.getString("user_id")
					);
				articles.add(article);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return articles;
	}
	public int setArticle(String title,String image_path,String content,int category_id, String user_id) {
		String sql = DB.SET_ARTICLE;
		int result = 0 ;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, title);
			pstmt.setString(2, image_path);
			pstmt.setString(3, content);
			pstmt.setInt(4, category_id);
			pstmt.setString(5, user_id);
			result = pstmt.executeUpdate();
			
		} catch(Exception e) {
			e.printStackTrace();
			return result;
		}
		return result;
	}

	public int addViewCount(int article_id) {
		String sql = DB.ADD_ARTICLE_VIEW_COUNT;
		int result = 0;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, article_id);
			result = pstmt.executeUpdate();
		} catch(Exception e) {
			e.printStackTrace();
			return result;
		}
		return result;
	}
	
	public ArticleDTO getArticleByArticleID(int article_id) {
		ArticleDTO article = null;
		String sql = DB.GET_ARTICLE_BY_ARTICLEID;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, article_id);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				article = new ArticleDTO(
						rs.getInt("article_id"),
						rs.getString("title"),
						rs.getString("image_path"),
						rs.getString("content"),
						rs.getInt("category_id"),
						rs.getDate("publication_date"),
						rs.getString("view_count"),
						rs.getString("user_id")
					);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return article;
	}
	
	public int delArticle(int article_id) {
		String sql = DB.DEL_ARTICLE;
		int result = 0;
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, article_id);
			result = pstmt.executeUpdate();
		} catch(Exception e) {
			e.printStackTrace();
			return result;
		}
		return result;
	}
}
