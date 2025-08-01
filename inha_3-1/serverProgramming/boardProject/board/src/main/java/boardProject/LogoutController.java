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

/**
 * Servlet implementation class LogoutController
 */
@WebServlet("/logout")
public class LogoutController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 세션 무효화
        HttpSession session = request.getSession();
        session.invalidate();  // 세션 제거

        // 로그아웃 후 로그인 페이지로 리다이렉트
        BoardDAO boardDAO = new BoardDAO();
		List<Board> boardList = boardDAO.getAllPosts();
		request.setAttribute("boardList", boardList);
		request.getRequestDispatcher("/WEB-INF/views/boardMain.jsp").forward(request, response);
    }
}



