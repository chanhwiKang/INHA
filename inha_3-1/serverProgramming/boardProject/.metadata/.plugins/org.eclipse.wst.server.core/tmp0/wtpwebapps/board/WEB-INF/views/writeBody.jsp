<%@page import="boardProject.Board"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
#content-container {
    margin-top: 45px;
    height: auto;
    display: flex;
    justify-content: center;
}

#register-container {
    background-color: #f8f9fa;
    width: 40%;
    height: auto;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
}

#reg-title {
    display: flex;
    justify-content: center;
    font-size: 24px;
    font-weight: bold;
    margin-bottom: 20px;
}

#input-container {
    display: flex;
    flex-direction: column;
    gap: 15px;
    width: 100%;
}

/* 제목 input 스타일 */
#input-container input {
    width: 100%;
    height: 40px;
    padding: 8px;
    box-sizing: border-box;
    font-size: 16px;
    border: 1px solid #ccc;
    border-radius: 4px;
}

/* 내용 textarea 스타일 */
#input-container textarea {
    width: 100%;
    height: 200px;
    padding: 8px;
    box-sizing: border-box;
    font-size: 16px;
    border: 1px solid #ccc;
    border-radius: 4px;
    resize: none; /* 크기 조절 비활성화 */
}

/* 버튼 스타일 */
#btn-container {
    margin-top: 20px;
    display: flex;
    justify-content: center;
    gap: 20px;
}

#cancle-btn, #submit-btn {
    width: 100px;
    height: 40px;
    font-size: 16px;
    background-color: #6c757d;
    color: #fff;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    transition: background 0.3s;
}

#cancle-btn, #submit-btn:hover {
    background-color: #495057;
}

/* 회원가입 버튼 색상 강조 */
#submit-btn {
    background-color: #4caf50;
}

#submit-btn:hover {
    background-color: #45a049;
}

</style>
<body>
<% Board boardContent = (Board) request.getAttribute("boardContent"); 
int postId;	
if (request.getAttribute("postId") == null)
{postId = -1;} else {
	postId = (int) request.getAttribute("postId");}
%>

<% if (boardContent == null){ %>
<form action="writePost" method="post" enctype="multipart/form-data">
<div id="content-container">
    <div id="register-container">
        <div id="reg-title">글쓰기</div>
        <div id="input-container">
            <input type="text" name="title" placeholder="제목을 입력하세요">
            <textarea name="content" placeholder="내용을 입력하세요"></textarea>
        </div>
        <div>파일 첨부</div>
        <input type="file" name="file" multiple><br><br>
        <div id="btn-container">
            <button type="button" id="cancle-btn" style="margin-right: 30px">취소</button>
            <button type="submit" id="submit-btn">등록</button>
        </div>
    </div>
</div>
</form>
<%} else {%>
<form action="updateBoard?postId=<%= postId %>" method="post" enctype="multipart/form-data">
<div id="content-container">
    <div id="register-container">
        <div id="reg-title">글쓰기</div>
        <div id="input-container">
            <input type="text" name="title" placeholder="제목을 입력하세요" value="<%= boardContent.getTitle()%>">
            <textarea name="content" placeholder="내용을 입력하세요"><%=boardContent.getContent() %></textarea>
        </div>
        <div>파일 첨부</div>
        <input type="file" name="file" multiple><br><br>
        <div id="btn-container">
            <button type="button" id="cancle-btn" style="margin-right: 30px">취소</button>
            <button type="submit" id="submit-btn">등록</button>
        </div>
    </div>
</div>
</form>
<%} %>
</body>
</html>