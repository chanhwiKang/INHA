package jspProject;

import java.sql.Date;

public class ArticleDTO {
	private int articleID;
	private String title;
	private String image_Path;
	private String content;
	private int categoryID;
	private Date publicationDate;
	private String viewCount;
	private String user_id;
	
	public ArticleDTO(int articleID, String title, String imagePath, String content, int categoryID, Date publicationDate, String viewCount, String user_id) {
		this.articleID = articleID;
		this.title = title;
		this.image_Path = imagePath;
		this.content = content;
		this.categoryID = categoryID;
		this.publicationDate = publicationDate;
		this.viewCount = viewCount;
		this.user_id = user_id;
	}
	
	public int getArticleID() {
		return articleID;
	}
	public void setArticleID(int articleID) {
		this.articleID = articleID;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getImage_Path() {
		return image_Path;
	}
	public void setImage_Path(String image_Path) {
		this.image_Path = image_Path;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public int getCategoryID() {
		return categoryID;
	}
	public void setCategoryID(int categoryID) {
		this.categoryID = categoryID;
	}
	public Date getPublicationDate() {
		return publicationDate;
	}
	public void setPublicationDate(Date publicationDate) {
		this.publicationDate = publicationDate;
	}
	public String getViewCount() {
		return viewCount;
	}
	public void setViewCount(String viewCount) {
		this.viewCount = viewCount;
	}

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	
	
}
