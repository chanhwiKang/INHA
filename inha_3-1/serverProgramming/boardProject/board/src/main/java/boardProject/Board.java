package boardProject;
import java.sql.Timestamp;

public class Board {
    private int id;
    private String title;
    private String author;
    private Timestamp createdAt;
    private String filePath;
    private boolean hasFile;
    private String content;

    public Board(int id, String title, String author, String content, Timestamp createdAt, boolean hasFile) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.createdAt = createdAt;
        this.hasFile = hasFile;
        this.content = content;
    }

    public Board(int id, String title, String author, String content, Timestamp createdAt, String filePath) {
    	this.id = id;
        this.title = title;
        this.author = author;
        this.createdAt = createdAt;
        this.filePath = filePath;
        this.content = content;
	}
    public Board() {}
	// Getters and Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Timestamp getCreatedAt() { return createdAt; }
    public boolean isHasFile() { return hasFile; }

	public void setId(int id) {
		this.id = id;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	public void setHasFile(boolean hasFile) {
		this.hasFile = hasFile;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
    
    
}
