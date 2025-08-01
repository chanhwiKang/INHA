package jspProject;

public class UsersDTO {
	private String user_id;
	private String user_pw;
	private boolean is_newsman;
	
	
	public UsersDTO(String user_id, String user_pw, boolean is_newsman) {
		this.user_id = user_id;
		this.user_pw = user_pw;
		this.is_newsman = is_newsman;
	}
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public String getUser_pw() {
		return user_pw;
	}
	public void setUser_pw(String user_pw) {
		this.user_pw = user_pw;
	}
	public boolean isIs_newsman() {
		return is_newsman;
	}
	public void setIs_newsman(boolean is_newsman) {
		this.is_newsman = is_newsman;
	}
	
	
}
