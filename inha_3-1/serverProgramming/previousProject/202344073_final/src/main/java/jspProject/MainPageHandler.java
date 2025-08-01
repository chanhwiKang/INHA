package jspProject;

import java.util.ArrayList;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MainPageHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) {
		int categoryID;
		if(request.getParameter("categoryID") == null) {
			categoryID = 0;
		}else {
			categoryID = Integer.parseInt(request.getParameter("categoryID"));			
		}
		
		
		ArrayList<ArticleDTO> latestArticles = new ArrayList<>();
		ArrayList<ArticleDTO> popularArticles = new ArrayList<>();
		
		ArticleDAO dbc = new ArticleDAO();
		if (categoryID == 0) {
			latestArticles = dbc.getArticlesSortedByDate();
		}else if(categoryID < 6){
			latestArticles = dbc.getArticlesSortedByCategoryIDdesc(categoryID);			
		}else {
			latestArticles = null;
		}
		popularArticles = dbc.getArticlesSortedByViewCount();
		
		request.setAttribute("latestArticles", latestArticles);
		request.setAttribute("popularArticles", popularArticles);
		request.setAttribute("categoryID", categoryID);
		
		return "/WEB-INF/view/mainPage";
	}

}
