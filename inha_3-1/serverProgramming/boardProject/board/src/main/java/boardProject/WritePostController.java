package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import dao.BoardDAO;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
/**
 * Servlet implementation class WritePost
 */
@WebServlet("/writePost")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024 * 2, // 2MB
	    maxFileSize = 1024 * 1024 * 10, // 10MB
	    maxRequestSize = 1024 * 1024 * 50 // 50MB
	)
public class WritePostController extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String title = request.getParameter("title");
        String content = request.getParameter("content");
        HttpSession session = request.getSession();
        String author = (String) session.getAttribute("username");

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

                // 파일 경로 리스트에 추가
                filePaths.add(filePath);
            }
        }

        // file_path는 여러 개의 파일 경로를 콤마로 구분하여 저장
        String filePathsString = String.join(",", filePaths);

        // DAO에 데이터 저장 요청
        BoardDAO boardDAO = new BoardDAO();
        boolean isSuccess = boardDAO.insertPost(title, content, author, filePathsString);

        if (isSuccess) {
            response.sendRedirect("board");
        } else {
            request.setAttribute("error", "글 작성에 실패했습니다.");
            request.getRequestDispatcher("/WEB-INF/views/writePost.jsp").forward(request, response);
        }
	}

}
