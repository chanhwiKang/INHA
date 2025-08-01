package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.BoardDAO;
import dao.UserDAO;

/**
 * Servlet implementation class DeleteBoard
 */
@WebServlet("/deleteBoard")
public class DeleteBoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BoardDAO boardDAO = new BoardDAO();
		int postId = Integer.parseInt(request.getParameter("postId"));
		boardDAO.deletePost(postId);
		request.getRequestDispatcher("board").forward(request, response);
	}
}
