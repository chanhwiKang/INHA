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
@WebServlet("/update")
public class UpdateController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BoardDAO boardDAO = new BoardDAO();
		Board board = new Board();
		int postId = Integer.parseInt(request.getParameter("postId"));
		board = boardDAO.getPostById(postId);
		request.setAttribute("boardContent", board);
		request.setAttribute("postId", postId);
		request.getRequestDispatcher("/WEB-INF/views/writeMain.jsp").forward(request, response);
	}
}
