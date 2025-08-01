package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import dao.UserDAO;

/**
 * Servlet implementation class RegisterController
 */
@WebServlet("/goRegister")
public class GoRegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		UserDAO userDAO = new UserDAO();
		List<User> userList = userDAO.getAllUsers();
		List<String> userID = new ArrayList<>();
		for (User user : userList) {
			userID.add(user.getId());
		}
		
		request.setAttribute("idList", userID);
		request.getRequestDispatcher("/WEB-INF/views/registerMain.jsp").forward(request, response);
	}

}
