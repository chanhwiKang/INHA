package jspProject;

import java.io.IOException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeleteArticleHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) throws IOException {
		int articleID = Integer.parseInt(request.getParameter("articleID"));
		ArticleDAO articleDAO = new ArticleDAO();
		articleDAO.delArticle(articleID);
		response.sendRedirect("MainPage.do");
		return null;
	}

}
