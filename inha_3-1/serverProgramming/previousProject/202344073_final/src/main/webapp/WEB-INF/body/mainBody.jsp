<%@page import="jspProject.ArticleDTO"%>
<%@page import="java.util.ArrayList"%>
<%@page import="jspProject.TodaysDate"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
.body-div {
	margin: 0 auto;
	display: flex;
	justify-content: center;
	max-width: 1080px;
	flex-direction: column;
}

.today-date {
	margin: 15px auto;
	display: flex;
	justify-content: center;
	color: #1e1e23;
	font-weight: bold;
	width: 90%;
}

.list-group {
	display: flex;
	justify-content: center;
}

.news-list-div {
	display: flex;
	justify-content: center;
}

.mainNews-div, .sideNews-div {
	padding: 0 30px 0 30px;
	border-width: 1px;
	border-style: solid;
	border-color: black #e9ecef #e9ecef #e9ecef;
	/* 순서대로: top, right, bottom, left */
}

.mainNews-div {
	width: 645px;
}

.sideNews-div {
	width: 330px;
}

.news-head-div {
	font-size: 16px;
	font-weight: bold;
	margin: 10px auto 2px 16px;
}

.thumb-img {
	max-width: 110px;
	max-height: 75px;
	width: 110px;
	height: 75px;
}

.thumb-div {
	width: 584px;
	height: 75px;
	padding-bottom: 15px;
	display: flex;
}

.thumb-news-title {
	font-size: 16px;
	color: #1e1e23;
	font-weight: bold;
}

.thumb-news-content {
	font-size: 13px;
	color: #767678;
}

.thumb-news-title, .thumb-news-content {
	padding-left: 15px;
}

a {
	text-decoration: none;
	color: inherit;
}

.thumb-link {
	height: 100%;
	width: 100%;
}

.today-date > div {
    display: flex;
    align-items: center;  /* 세로 중앙 정렬 */
}

.today-date .date-div {
    flex-grow: 1;  /* 중앙에 위치 */
    text-align: center; /* 날짜를 가운데 정렬 */
}

.today-date .button-div {
    margin-left: auto;  /* 오른쪽 끝으로 정렬 */
}
</style>
<body>
	<%
	TodaysDate todaysDate = new TodaysDate();
	String date = todaysDate.getDate();

	ArrayList<ArticleDTO> latestArticles = (ArrayList<ArticleDTO>) request.getAttribute("latestArticles");
	ArrayList<ArticleDTO> popularArticles = (ArrayList<ArticleDTO>) request.getAttribute("popularArticles");
	%>
	<div class="body-div">
	  <div style="display: flex; justify-content: space-between;">
		<div class="today-date">
			<div style="width: 43%;"></div>
		    <div class="date-div">
		        <h4><%= date %></h4>  <!-- 오늘 날짜를 중앙에 위치 -->
		    </div>
		    <div class="button-div">
		    	<c:if test="${user.is_newsman == true}">
		        	<button type="button" class="btn btn-outline-primary" onclick="location.href='Write.do'">기사 작성</button>
		        </c:if><c:if test="${user.is_newsman == false}">
		        </c:if>
		    </div>
		</div>
	  </div>
		<div class="news-list-div">
			<div class="mainNews-div">
				<div class="news-head-div">최신 뉴스</div>
				<div class="news-recent-div">
					<ul class="list-group list-group-flush">
						<c:forEach var="article" items="${latestArticles }">
							<li class="list-group-item">
								<div>
									<div class="thumb-div">
										<a href="Article.do?articleID=${article.articleID}"> <img
											class="thumb-img" alt="thumb"
											src="image/${article.image_Path }">
										</a>
										<div>
											<div class="thumb-news-title">
												<a href="Article.do?articleID=${article.articleID}">
													${article.title } </a>
											</div>
											<!--  본문이 40자를 넘어가면 subString -->
											<c:if test="${article.content.length() >= 40 }">
												<div class="thumb-news-content">
													<a href="Article.do?articleID=${article.articleID}"
														class="thumb-link"> ${article.content.substring(0, 40) }...</a>
												</div>
											</c:if>
											<!-- 본문이 40자를 넘어가지 않으면 그대로 출력 -->
											<c:if test="${article.content.length() < 40 }">
												<div class="thumb-news-content">
													<a href="Article.do?articleID=${article.articleID}"
														class="thumb-link"> ${article.content } </a>
												</div>
											</c:if>
										</div>
									</div>
								</div>
							</li>
						</c:forEach>
					</ul>
				</div>
			</div>
			<%@ include file="/WEB-INF/module/side.jsp"%>
		</div>
	</div>
</body>
</html>