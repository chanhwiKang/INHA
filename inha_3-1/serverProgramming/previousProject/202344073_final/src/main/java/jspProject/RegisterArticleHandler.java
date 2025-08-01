package jspProject;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

public class RegisterArticleHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) throws IOException {
		// 기사 등록을 위한 handler
		HttpSession session = request.getSession();
		if (session.getAttribute("user") == null) { // 로그인하지 않은채로 접근시 mainPage로
	        response.sendRedirect("MainPage.do");
	        return null;
	    }
		UsersDTO user = (UsersDTO) session.getAttribute("user");
		if (!user.isIs_newsman()){ // 기자가 아닐시 mainPage로
	        response.sendRedirect("MainPage.do");
	        return null;
	    }
		
		String url = request.getServletContext().getRealPath("image");
		int size = 100*1024*1024;
		MultipartRequest multi = new MultipartRequest(
											request, 
											url, 
											size, 
											"utf-8", 
											new DefaultFileRenamePolicy() );
		
		if (multi.getParameter("inputGroupSelect02") == null) { // mainPage -> writePage
			response.sendRedirect("Write.do");
			return null;
		}
		File uploadedFile = multi.getFile("inputGroupFile03");
		int category = Integer.parseInt(multi.getParameter("inputGroupSelect02"));
		if (category == 9) { // category 선택 안함.
			request.setAttribute("message", "카테고리를 선택해주세요.");
			return "/WEB-INF/view/writePage";
		} else if ((multi.getParameter("title") == null) || multi.getParameter("title").trim().isEmpty()) {
			request.setAttribute("message", "제목을 입력해주세요.");
			return "/WEB-INF/view/writePage";
		} else if ((multi.getParameter("text") == null) || multi.getParameter("text").trim().isEmpty()) {
			request.setAttribute("message", "본문을 입력해주세요.");
			return "/WEB-INF/view/writePage";
		} else if ((multi.getFile("inputGroupFile03") == null) || (uploadedFile.length() == 0)) { 
			request.setAttribute("message", "이미지를 첨부해주세요.");
			return "/WEB-INF/view/writePage";
	 	}
		String title = multi.getParameter("title");
		String text = multi.getParameter("text");
		String imageFilePath = multi.getFilesystemName("inputGroupFile03");
		ArticleDAO articleDao = new ArticleDAO();
		
		
		
		articleDao.setArticle(title, imageFilePath, text, category, user.getUser_id());
		
		response.sendRedirect("MainPage.do");
		return null;
	}
	
}
