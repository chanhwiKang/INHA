package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import dao.BoardDAO;
import dao.UserDAO;

/**
 * Servlet implementation class LoginController
 */
@WebServlet("/login")
public class TryLoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
        String password = request.getParameter("password");
		
        UserDAO userDAO = new UserDAO();
        List<User> userList =  userDAO.getAllUsers();
        
     // 로그인 검증 로직
        boolean isAuthenticated = false;
        for (User user : userList) {
        	System.out.println(user.getId() + "|" + user.getPassword());
            if (user.getId().equals(username) && user.getPassword().equals(password)) {
                isAuthenticated = true;

                // 세션 생성 및 사용자 정보 저장
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("userId", user.getId());

                break;
            }
        }

        // 로그인 성공/실패 분기 처리
        if (isAuthenticated) {		
        	BoardDAO boardDAO = new BoardDAO();
    		List<Board> boardList = boardDAO.getAllPosts();
    		request.setAttribute("boardList", boardList);
        	request.getRequestDispatcher("/WEB-INF/views/boardMain.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "아이디 또는 비밀번호가 잘못되었습니다.");
            request.getRequestDispatcher("/WEB-INF/views/loginMain.jsp").forward(request, response);
            
        }
        
	}

}
