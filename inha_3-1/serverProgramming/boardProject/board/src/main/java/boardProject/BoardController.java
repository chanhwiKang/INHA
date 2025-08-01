package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.Console;
import java.io.IOException;
import java.util.List;

import org.apache.tomcat.jdbc.pool.DataSource;

import dao.BoardDAO;

/**
 * Servlet implementation class BoardController
 */
@WebServlet({"/index.jsp", "/board"})
public class BoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BoardDAO boardDAO = new BoardDAO();
		List<Board> boardList = boardDAO.getAllPosts();
		request.setAttribute("boardList", boardList);
		request.getRequestDispatcher("/WEB-INF/views/boardMain.jsp").forward(request, response);


	}
}
