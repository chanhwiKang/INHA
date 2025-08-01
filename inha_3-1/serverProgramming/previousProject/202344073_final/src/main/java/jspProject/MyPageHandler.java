package jspProject;

import java.io.IOException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class MyPageHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) throws IOException {
		if (request.getSession() == null) { // 로그인하지 않은채 접근을 처리
			response.sendRedirect("MainPage.do");
			return null;
		}
		
		if ((request.getParameter("user_current_pw") == null) || (request.getParameter("user_pw") == null)) {
			if (request.getParameter("pwChange") == null) { // MyPage에 입장 시 처리
				return "/WEB-INF/view/myPage";				
			}
			request.setAttribute("message", "입력한 정보를 다시 확인해주세요."); // 입력 칸을 비운채 '비밀번호 변경' 버튼을 눌렀을 때 처리
			return "/WEB-INF/view/myPage";
		}
		
		// 비밀번호 변경을 위한 처리
		HttpSession session = request.getSession();
		UsersDTO usersDTO = (UsersDTO) session.getAttribute("user");
		
		if (usersDTO.getUser_pw().equals(request.getParameter("user_current_pw"))) { // 현재 db 비밀번호 == 현재 입력한 비밀번호
			UsersDAO usersDAO = new UsersDAO();
			usersDAO.ChangePW(request.getParameter("user_pw"), usersDTO.getUser_id());
			request.setAttribute("message", "비밀번호가 변경되었습니다.");
			return "/WEB-INF/view/myPage";
		}
		request.setAttribute("message", "비밀번호를 확인해주세요."); // 현재 db 비밀번호 != 현재 입력한 비밀번호
		return "/WEB-INF/view/myPage";
	}
	
}
