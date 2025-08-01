package jspProject;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class RegisterHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) throws IOException {	
		HttpSession session = request.getSession();
		if (session.getAttribute("user") != null) { // 이미 로그인한 채로 접근한것에 대한 처리
	        response.sendRedirect("MainPage.do");
	        return null;
	    }
		
		if((request.getParameter("inlineRadioOptions") == null) || (request.getParameter("inlineRadioOptions").equals("")) ||
				(request.getParameter("user_id") == null) || (request.getParameter("user_id").equals("")) ||
				(request.getParameter("user_pw") == null) || (request.getParameter("user_pw").equals("")) ) {
			
			if(request.getParameter("register") != null) { // 정보를 제대로 입력하지 않은것에 대한 처리
				request.setAttribute("message", "올바른 정보를 입력해주세요.");
				return "/WEB-INF/view/registerPage";
			}
			
			return "/WEB-INF/view/registerPage"; // Register Page 입장 시 처리
		}
		
		UsersDAO usersDAO = new UsersDAO();
		ArrayList<UsersDTO> users = usersDAO.GetUserInfo();
		String userType = request.getParameter("inlineRadioOptions");
		boolean isNewsmain = userType.equals("newsman") ? true:false;
		String userID = request.getParameter("user_id");
		String userPW = request.getParameter("user_pw");
		
		for (UsersDTO user : users) { // id 중복여부 확인
			if(user.getUser_id().equals(userID)) {
				request.setAttribute("message", "이미 존재하는 아이디입니다.");
				return "/WEB-INF/view/registerPage";
			}
		}
		usersDAO.SetUserInfo(userID, userPW, isNewsmain);
		
		response.sendRedirect("Login.do");
		return null;
	}

}
