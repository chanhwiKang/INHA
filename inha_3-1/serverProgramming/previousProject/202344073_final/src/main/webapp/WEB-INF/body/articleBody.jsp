<%@page import="jspProject.ArticleDTO"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix = "c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
	.body-div{
		margin: 0 auto;
		max-width: 1080px;		
		display: flex;
		justify-content: center;
	}
	.body-div, .comment-div{
		padding-top: 20px;
		width: 750px;
	}
	.article-div{
		width: 750px;
		padding: 0 30px 0 30px;
		border-width: 1px;
		border-style: solid;
		border-color: #ffffff #e9ecef #ffffff #ffffff; /* 순서대로: top, right, bottom, left */
	}
	.article-title-div{
		font-size: 30px;
		font-weight: bold;
	}
	.sideNews-div{ 
		width: 330px;
		padding-left: 30px; position: sticky; /* 스크롤에 따라 고정 */
    top: 20px; /* 위쪽 간격 설정 */
    align-self: flex-start; /* 컨테이너의 상단에 위치 */
	}
	a{
		text-decoration: none;
		color: inherit;
	}
</style>
<body>
<%
	ArrayList<ArticleDTO> articles = (ArrayList<ArticleDTO>) request.getAttribute("filterdArticlesByArticleID");
	ArticleDTO article = articles.get(0);
	ArrayList<ArticleDTO> popularArticles = (ArrayList<ArticleDTO>) request.getAttribute("popularArticles");

%>
<div class="body-div">
	<div style="display: flex; justify-content: center; flex-direction: column;">
		<div class="article-div">
			<div class="article-header-div">
				<div class="article-title-div"><%=article.getTitle() %></div>
				<div style="display: flex; justify-content: space-between;">
				  <div class="article-date-div"><%=article.getPublicationDate() %></div>
				  <div class="article-date-div">조회수: <%=article.getViewCount() %>회</div>
				</div>
				<div style="display: flex; justify-content: space-between;">
					<div>
					작성한 기자: <%=article.getUser_id() %>
					</div>
					<div>
					  <form class="input-group mb-3" action="DeleteArticle.do" method="POST">
					  <input type="hidden" name="articleID" value="<%=article.getArticleID() %>">
					  <c:choose>
						<c:when test="${isWriter}">
		        	      <button type="submit" class="btn btn-outline-primary">기사 삭제</button>
		        	    </c:when>
		        	    <c:otherwise>
		        	      
		        	    </c:otherwise>
		        	  </c:choose>
		        	  </form>
		        	</div>
				</div><hr>
			</div><br>
			<div class="article-body-div">
				<img alt="image" src="image/<%=article.getImage_Path() %>" style="width: 690px;">
				<%=article.getContent() %><br>
			</div>
		<hr>
		</div>
		<form class="input-group mb-3" action="">
		  <input type="hidden" name="articleID" value="<%=article.getArticleID() %>">
		  <c:if test="${user == null }">
		    <input type="text" class="form-control" placeholder="로그인 후 작성 가능합니다." disabled="disabled" aria-label="Recipient's username" aria-describedby="button-addon2">
		    <button class="btn btn-outline-secondary" type="button" disabled="disabled" id="button-addon2">작성</button>
		  </c:if><c:if test="${user != null }">
		    <input type="text" class="form-control" name="context" placeholder="댓글을 입력해주세요." aria-label="Recipient's username" aria-describedby="button-addon2">
		    <button class="btn btn-outline-secondary" type="submit" id="button-addon2">작성</button>
		  </c:if>
		</form>
		<div class="comment-div">
			<table class="table table-striped table-hover">
			 <tbody>
			   <c:forEach var="comment" items="${comments}">
			    <tr>
			      <th scope="row" style="width: 15%">${comment.user_id }</th>
			      <td style="width: 70%">${comment.content }</td>
			      <td style="width: 15%">${comment.comment_date}</td>
			    </tr>
			   </c:forEach> 
			  </tbody>
			</table>
		</div>
	</div>
	<div>
	<%@ include file="/WEB-INF/module/side.jsp" %>
	</div>
</div>
</body>
</html>