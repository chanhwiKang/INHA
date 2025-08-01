<%@page import="boardProject.Board"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
#table-container{
	display: flex;
	flex-direction: column;
	justify-content: center;
}
#title-container{
	display: flex;
	justify-content: center;
}
#content-container{
	display: flex;
	justify-content: center;
}
#sub-nav-container{
	display: flex;
	justify-content: space-around;
}
table {
    width: 60%;
    border-collapse: collapse; /* <-- 두 줄 문제 해결! */
    margin-top: 20px;
}

th, td {
    border: 1px solid #ddd; /* 한 줄만 나오게 정리된 테두리 */
    padding: 12px;
    text-align: center;
}

thead {
    background-color: #4CAF50;
    color: white;
    font-weight: bold;
}
</style>
<body>
<%
	List<Board> boardList = (List<Board>) request.getAttribute("boardList"); 
	String username = (String) session.getAttribute("username");
%>
<div id="table-container">
	<div id="title-container">
		<h2>게시판</h2>
	</div>
	<div id="sub-nav-container">
		<div>총 <%=boardList.size() %>건의 게시물</div>
		<form style="display: flex">
		<div>
			<!-- <input type="text"> -->
		</div>
		<div>
			<!-- <button>검색</button> -->
		</div>
		</form>
	</div>
	<div id="content-container">
	<table>
		<thead>
			<tr>
				<td>번호</td>
				<td>제목</td>
				<td>작성자</td>
				<td>작성일</td>
				<td>첨부파일</td>
			</tr>
		</thead>
		<tbody>
			<tr>
			<%
				if (boardList != null && !boardList.isEmpty()){
					for (Board post : boardList) {	
			%>
				<td><%= post.getId() %></td>
                <td><a href="viewPost?id=<%= post.getId() %>"><%= post.getTitle() %></a></td>
                <td><%= post.getAuthor() %></td>
                <td><%= post.getCreatedAt() %></td>
                <td><%= post.isHasFile() ? "📎" : "-" %></td>
			</tr>
			<%
					}
				}
			%>
		</tbody>
	</table>
	</div>
	<div style="
    		display: flex; justify-content: center; margin-top: 20px;">
	<%if (username != null){ %>
		<a href="write"><button id="btn2-container">글쓰기</button></a>
	<%}%>
	</div>
</div>
</body>
</html>