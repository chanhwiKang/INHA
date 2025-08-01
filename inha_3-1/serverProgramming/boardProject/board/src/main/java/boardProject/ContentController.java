package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.BoardDAO;

/**
 * Servlet implementation class ContentController
 */
@WebServlet("/viewPost")
public class ContentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // URL 파라미터로 전달된 'id' 값을 받는다
        int postId = Integer.parseInt(request.getParameter("id"));

        // 받은 ID로 게시글을 조회하는 로직을 추가
        BoardDAO boardDAO = new BoardDAO();
        Board post = boardDAO.getPostById(postId); // 예시: ID로 게시글을 조회하는 메소드
        
        System.out.println(post.getTitle());
        
        // 게시글 정보를 request에 저장하고, 해당 JSP로 포워딩
        request.setAttribute("post", post);
        request.getRequestDispatcher("/WEB-INF/views/contentMain.jsp").forward(request, response);
    }

}
