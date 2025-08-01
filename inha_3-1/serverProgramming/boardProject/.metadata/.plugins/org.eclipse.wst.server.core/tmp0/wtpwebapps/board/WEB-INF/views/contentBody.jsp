<%@page import="boardProject.Board"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>게시판 글 보기</title>
    <link rel="stylesheet" href="styles.css">
</head>
<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f4f4f4;
    margin: 0;
    padding: 0;
}

.container {
    width: 80%;
    max-width: 900px;
    margin: 20px auto;
    background-color: #fff;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.post {
    margin-bottom: 20px;
}

.post-title {
    font-size: 2rem;
    color: #333;
    margin-bottom: 15px;
}

.post-content {
    font-size: 1.1rem;
    color: #555;
    margin-bottom: 15px;
}

.post-attachment {
    font-size: 1rem;
    color: #333;
}

.post-attachment a {
    color: #007BFF;
    text-decoration: none;
}

.post-attachment a:hover {
    text-decoration: underline;
}

.back-button {
    text-align: center;
}

.back-button button {
    padding: 10px 20px;
    font-size: 1rem;
    background-color: #007BFF;
    color: #fff;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

.back-button button:hover {
    background-color: #0056b3;
}
</style>
<body>
<%
Board post = (Board) request.getAttribute("post"); 
String username = (String) session.getAttribute("username");
boolean isAdmin = "admin".equals(username);
boolean isAuthor = username != null && username.equals(post.getAuthor());
%>
<div class="container">
    <div class="post">
        <h1 class="post-title"><%=post.getTitle() %></h1>
        <div class="post-content">
            <p><%=post.getContent() %></p>
        </div>
        <div class="post-attachment">
            <% 
                String filePaths = post.getFilePath();
                if (filePaths != null && !filePaths.isEmpty()) {
                    String[] files = filePaths.split(",");
                    if (files.length > 0) {
                        out.println("<p><strong>첨부 파일:</strong></p>");
                        for (String file : files) {
                            out.println("<p><a href='DownloadFileController?filePath=" + file + "'>다운로드: " + file + "</a></p>");
                        }
                    }
                } else { 
            %>
                <p>첨부파일이 없습니다.</p>
            <% 
                }
            %>
        </div>
    </div>
    <div class="back-button">
    <a href="board"><button>목록으로 돌아가기</button></a>

    <% if (isAdmin) { %>
        <a href="deleteBoard?postId=<%=post.getId()%>">
            <button>글 삭제</button>
        </a>
        <a href="update?postId=<%=post.getId()%>">
            <button>글 수정</button>
        </a>
    <% } else if (isAuthor) { %>
        <a href="update?postId=<%=post.getId()%>">
            <button>글 수정</button>
        </a>
    <% } %>
</div>
</div>

</body>
</html>
