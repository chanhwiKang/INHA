package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import dao.BoardDAO;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/updateBoard")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class updateBoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    
	    request.setCharacterEncoding("UTF-8");

	    String title = request.getParameter("title");
	    String content = request.getParameter("content");
	    String postIdParam = request.getParameter("postId");

	    int postId = Integer.parseInt(postIdParam);

	    // 파일 처리
	    List<String> filePaths = new ArrayList<>();
	    for (Part filePart : request.getParts()) {
	        if ("file".equals(filePart.getName()) && filePart.getSize() > 0) {
	            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
	            String uploadDir = getServletContext().getRealPath("/uploads");
	            File uploadPath = new File(uploadDir);

	            if (!uploadPath.exists()) {
	                uploadPath.mkdirs();
	            }

	            String filePath = "/uploads/" + fileName;
	            filePart.write(uploadPath + File.separator + fileName);
	            filePaths.add(filePath);
	        }
	    }

	    String filePathsString = String.join(",", filePaths);  // 콤마로 연결된 문자열

	    BoardDAO boardDAO = new BoardDAO();
	    boardDAO.updatePost(postId, title, content, filePathsString);

	    response.sendRedirect("board");
	}
}
