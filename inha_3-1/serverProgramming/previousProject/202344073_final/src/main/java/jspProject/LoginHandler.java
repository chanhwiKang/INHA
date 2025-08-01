package jspProject;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) throws IOException {
		HttpSession session = request.getSession();
		if (session.getAttribute("user") != null) {// 로그인하지 않은채 접근을 처리
	        response.sendRedirect("MainPage.do");
	        return null;
	    }
		
		if((request.getParameter("inlineRadioOptions") == null) || 
				(request.getParameter("id") == null) || 
				(request.getParameter("pw") == null)) {// 1. 처음 LoginPage 접근 시
			return "/WEB-INF/view/loginPage";			//2. 입력 상 누락이 있을 시 다시 LoginPage로
		}
		
		// 이후 로그인 처리
		String userType = request.getParameter("inlineRadioOptions");
		boolean isNewsmain = userType.equals("newsman") ? true:false;
		String userID = request.getParameter("id");
		String userPW = request.getParameter("pw");
		boolean isMatch = false;
		
		
		UsersDAO usersDAO = new UsersDAO();
		ArrayList<UsersDTO> users = usersDAO.GetUserInfo();
		UsersDTO userDTO = null;
		for (UsersDTO user : users) {
			if((user.getUser_id().equals(userID)) && (user.getUser_pw().equals(userPW)) && (user.isIs_newsman() == isNewsmain)) {
				isMatch = true;
				userDTO = new UsersDTO(userID, userPW, isNewsmain);
				break;
			}
		}
		if (isMatch) {
	        session.setAttribute("user", userDTO);
	        response.sendRedirect("MainPage.do");
	        return null;
		}
		
		request.setAttribute("message", "회원정보를 다시 확인해주세요.");
		return "/WEB-INF/view/loginPage";
	}

}
