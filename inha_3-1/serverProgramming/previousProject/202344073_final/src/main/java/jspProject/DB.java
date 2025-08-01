package jspProject;

public class DB {
	public static final String URL = "jdbc:mysql://localhost:3306/newsfeeddb";
	public static final String dbID= "root";
	public static final String dbPW= "rootpw";
	
	public static final String GET_ALL_ARTICLES = "select * from article";
	public static final String GET_ARTICLES_SORTED_BY_DATE = "select * from article order by publication_date desc";
	public static final String GET_ARTICLES_SORTED_BY_VIEWCOUNT = "select * from article order by view_count desc";
	public static final String GET_ARTICLES_BY_CATEGORYID = "select * from article where category_id= ? ";
	public static final String GET_ARTICLES_BY_ARTICLEID = "select * from article where article_id=?";
	public static final String GET_ARTICLES_BY_CATEGORYID_DESC = "select * from article where category_id = ? order by publication_date desc";
	public static final String SET_ARTICLE = "insert into article(title, image_path, content, category_id, user_id) values(?, ?, ?, ?, ?)";
	public static final String ADD_ARTICLE_VIEW_COUNT = "update article set view_count = view_count+1 where article_id = ?";
	public static final String GET_ARTICLE_BY_ARTICLEID = "select * from article where article_id = ?";
	public static final String DEL_ARTICLE = "delete from article where article_id = ?";
	
	public static final String SET_USER_INFO = "INSERT INTO users VALUES (?, ?, ?)";
	public static final String GET_USER_INFO = "SELECT * FROM users";
	public static final String CHANGE_USER_PW= "update users set user_pw = ? where user_id = ?";	
	public static final String GET_USER_INFO_BY_ID = "select * from users where user_id = ?";
	
	public static final String GET_COMMENT_SORTED_BY_ARTICLEID = "select * from comments where article_id = ? order by comment_date";
	public static final String SET_COMMENT = "INSERT INTO comments (article_id, user_id, content) VALUES (?, ?, ?)";
}
