<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
	.list-group-item{
		display: flex;
		justify-content: center;
	}
	.news-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.news-title {    
	flex: 1; /* 제목이 이미지보다 더 많은 공간을 차지하도록 설정 */
    margin-right: 10px; /* 제목과 이미지 사이에 간격을 추가 */
    word-wrap: break-word; /* 긴 단어가 있을 경우 개행하도록 설정 */
    word-break: break-all; /* 너무 긴 단어는 강제로 개행되도록 설정 */
}

.news-image img {
    width: 100px;
    height: auto;
}
	
</style>
<body>
<div class="sideNews-div">
    <div class="news-head-div">
        많이본 뉴스
    </div>
    <div class="news-recent-div">
        <ul class="list-group list-group-flush">
        	<c:forEach var="article" items="${popularArticles}" end="5">
            <li class="list-group-item">
                <a href="Article.do?articleID=${article.articleID}">
                    <!-- 기사 제목과 이미지가 포함된 div -->
                    <div class="news-item">
                        <!-- 기사 제목 -->
                        <div class="news-title">${article.title }</div>
                        <!-- 기사의 섬네일 이미지 -->
                        <div class="news-image">
                            <img src="${pageContext.request.contextPath}/image/${article.image_Path }" alt="기사 이미지" style="width:100px; height:auto;">
                        </div>
                    </div>
                </a>
            </li>
            </c:forEach><!-- 
            <li class="list-group-item">A second item</li>
            <li class="list-group-item">A third item</li>
            <li class="list-group-item">A fourth item</li>
            <li class="list-group-item">And a fifth one</li> -->
        </ul>
    </div>
</div>

</body>
</html>