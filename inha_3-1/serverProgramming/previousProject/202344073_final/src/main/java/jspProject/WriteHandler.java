package jspProject;

import java.io.IOException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class WriteHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) throws IOException {
		// 기사 작성 페이지로의 이동을 위한 handler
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
		
		
		
		return "/WEB-INF/view/writePage";
	}

}
