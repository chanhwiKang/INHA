<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
body { margin: 0px}
#nav-container {
    height: auto;
    display: flex;
    color: 1e1e1e;
    font-size: 18px;
    border: 1px solid gray;
    justify-content: space-between;
}
#right-container{
	display: flex;
}
#board-container{
	padding: 10px;
	width: fit-content;
	border-right: 1px solid gray;
}
#welcome-container{
    width: fit-content;
    padding-top: 10px;
    padding-right: 10px;
    padding-bottom: 10px;
}
#login-container{
    width: fit-content;
    padding: 10px;
}
#register-btn-container{
    width: fit-content;
    padding: 10px;
}
</style>
<body>
<% String username = (String) session.getAttribute("username");  %>
<div id="nav-container">
	<div id="board-container">게시판</div>
	<div id="right-container">
	<%if (username == null){ %>
		<div id="welcome-container">로그인해주세요.</div>
	<%} else { %>
		<div id="welcome-container"><%=username %>님, 반갑습니다.</div>
	<%} %>	
	<div id="login-container">
	<%if (username == null){ %>
		<a href="<%= request.getContextPath() %>/views/loginMain.jsp">
    <button id="nav-btn1-container">로그인</button>
</a>
	<%} else { %>
		<a href="logout"><button id="nav-btn1-container">로그아웃</button></a>
	<%} %>	
	</div>
	<div id="register-btn-container">
	<%if (username == null){ %>
		<a href="<%= request.getContextPath() %>/goRegister">
    <button id="nav-btn2-container">회원가입</button>
</a>
	<%}%>
	</div>
	</div>
	
</div>
</body>
</html>