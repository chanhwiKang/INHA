package jspProject;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class FindHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) throws IOException {
		HttpSession session = request.getSession();
		if (session.getAttribute("user") != null) {// 로그인상태 접근을 처리
	        response.sendRedirect("MainPage.do");
	        return null;
	    }
		System.out.println(111);
		if (request.getParameter("id") == null) {
			if(request.getParameter("tryfind") == null) { // 처음 LoginPage 접근 시
				System.out.println(122);
				return "/WEB-INF/view/findPage";					
			}
		}
		
		if (request.getParameter("id") == "") {  //입력 상 누락이 있을 시 
			System.out.println(133);
			request.setAttribute("message", "아이디를 입력해주세요.");
			return "/WEB-INF/view/findPage";
				
		}
		System.out.println(222);
		String typedID = request.getParameter("id");
		UsersDAO usersDAO = new UsersDAO();
		UsersDTO usersDTO = null;
		ArrayList<UsersDTO> users = usersDAO.GetUserInfo();
		for (UsersDTO user : users) { // id 존재 여부 확인
			if(user.getUser_id().equals(typedID)) { // id 존재 시 해당 계정 저장
				usersDTO = usersDAO.getUserbyID(typedID);
				break;
			}
		}
		System.out.println(333);
		if (usersDTO == null) {
			request.setAttribute("message", "해당 아이디가 없습니다.");
			return "/WEB-INF/view/findPage";
		}
		System.out.println(444);
		request.setAttribute("message", "비밀번호는" + usersDTO.getUser_pw() + "입니다.");
		return "/WEB-INF/view/findPage";
	}

}
