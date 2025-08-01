package boardProject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * Servlet implementation class DownloadFileController
 */
@WebServlet("/DownloadFileController")
public class DownloadFileController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 다운로드할 파일 경로 받아오기
		String filePath = request.getParameter("filePath");

		// 실제 파일 경로 (서버에서 파일이 저장된 위치)
		String uploadDir = getServletContext().getRealPath("/uploads");

		// filePath가 "/"로 시작하면 이를 제거
		if (filePath.startsWith("/uploads/")) {
		    filePath = filePath.substring("/uploads/".length());  // "/uploads/" 부분을 제거
		}

		// 경로 합치기
		File file = new File(uploadDir, filePath); // File.separator를 사용하여 OS에 맞는 경로 구분자 자동 처리
		System.out.println(uploadDir); // 경로 확인
		System.out.println(filePath);
		System.out.println(uploadDir + File.separator + filePath);
		
		
        // 파일이 존재하는지 확인
        if (file.exists()) {
            // 파일명과 MIME 타입 설정
            String fileName = file.getName();
            String mimeType = getServletContext().getMimeType(fileName);

            // MIME 타입이 null이면 기본적으로 바이너리 형식으로 설정
            if (mimeType == null) {
                mimeType = "application/octet-stream"; // 기본적으로 바이너리 형식
            }

            // 파일이 PNG 형식일 경우 MIME 타입을 "image/png"로 설정
            if (fileName.toLowerCase().endsWith(".png")) {
                mimeType = "image/png";
            }
            
            String encodedFileName = java.net.URLEncoder.encode(fileName, "UTF-8");
            encodedFileName = encodedFileName.replaceAll("\\+", "%20");  // +를 %20으로 대체하여 공백 처리
            
            // 응답 헤더 설정
            response.setContentType(mimeType);
            response.setContentLength((int) file.length());
            response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + encodedFileName);

            // 파일을 클라이언트로 전송
            try (FileInputStream in = new FileInputStream(file); 
                 OutputStream out = response.getOutputStream()) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
            }
        } else {
            response.getWriter().write("파일을 찾을 수 없습니다.");
        }
    }

}
