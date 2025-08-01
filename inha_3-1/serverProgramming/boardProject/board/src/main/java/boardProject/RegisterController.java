package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.UserDAO;

/**
 * Servlet implementation class RegisterController
 */
@WebServlet("/register")
public class RegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("register Controller");
		String id = request.getParameter("userID");
		String pw = request.getParameter("userPW");
		String name = request.getParameter("userName");
		UserDAO userDAO = new UserDAO();
		
		userDAO.insertUser(id, pw, name);
		request.getRequestDispatcher("board").forward(request, response);
	}

}
