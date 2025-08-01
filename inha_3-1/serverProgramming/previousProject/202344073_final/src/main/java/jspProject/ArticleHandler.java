package jspProject;

import java.util.ArrayList;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ArticleHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) {
		HttpSession session = null;
		
		if(request.getSession() != null) {
			session = request.getSession();			
		}
		
//		카테고리에 맞는 기사, 조회순 기사
		ArrayList<ArticleDTO> filterdArticlesByArticleID = new ArrayList<>();
		int articleID = Integer.parseInt(request.getParameter("articleID"));
		ArrayList<ArticleDTO> popularArticles = new ArrayList<>();
		ArrayList<CommentDTO> comments = new ArrayList<>();
		
		ArticleDAO dbc = new ArticleDAO();// 조회수 +1
		dbc.addViewCount(articleID);
		CommentDAO commentDAO = new CommentDAO();
		popularArticles = dbc.getArticlesSortedByViewCount();
		filterdArticlesByArticleID = dbc.getArticlesByArticleID(articleID);
	
		UsersDTO user = (UsersDTO) session.getAttribute("user");
		if((request.getParameter("context") != null ) && (session != null)) {
			commentDAO.SetComments(articleID, user.getUser_id(), request.getParameter("context"));
		}
		
		boolean isWriter = false;
		if(user != null) {
			if ((user.getUser_id()).equals(dbc.getArticleByArticleID(articleID).getUser_id())) { // 접속한 계정으로 작성한 기사일 경우
				isWriter = true;
			}
		}
		comments = commentDAO.GetCommentsByCatetoryID(articleID);
		
		request.setAttribute("isWriter", isWriter);
		request.setAttribute("popularArticles", popularArticles);
		request.setAttribute("filterdArticlesByArticleID", filterdArticlesByArticleID);
		request.setAttribute("comments", comments);
		return "/WEB-INF/view/articlePage";
	}
	
}
