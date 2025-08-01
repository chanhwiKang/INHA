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
	.top-hr {
    	margin: 0 !important; 
	}
	.top-nav{
		display: flex;
		justify-content: space-between;
	    background-color: #007bff; 
	}
	#main .nav-link {
	    color: white; 
  		display: inline-block;	
  		width: auto;
  	}
  	#main {
  		background-color: #007bff;
  	}
  	.nav-fill{
  		width: 70%;
  	}
</style>
<body>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
<div class="top-nav">
	<div style="width: 15%;"></div>
	<ul class="nav nav-pills nav-fill" id="main">
	  <li class="nav-item">
	    <a class="nav-link nav-main" aria-current="page" href="MainPage.do?categoryID=0">Inha News</a>
	  </li>
	  <div class="btn-group" role="group" aria-label="Basic example">
	  </div>	
	</ul>
	<div style="width: 15%;">
	  <c:if test="${user == null }">
		<button type="button" class="btn btn-primary top-btn" onclick="location.href='Login.do'">로그인</button>
	  	<button type="button" class="btn btn-primary top-btn" onclick="location.href='Register.do'">회원가입</button>
	  </c:if>
	  <c:if test="${user != null }">
		<button type="button" class="btn btn-primary top-btn" onclick="location.href='MyPage.do'">마이페이지</button>
	  	<button type="button" class="btn btn-primary top-btn" onclick="location.href='Logout.do'">로그아웃</button>
	  </c:if>
	</div>
</div>
<ul class="nav nav-underline justify-content-center" id="underlineNav">
  <li class="nav-item">
    <a class="nav-link nav-main" aria-current="page" href="MainPage.do?categoryID=0">모아보기</a>
  </li>
  <li class="nav-item">
    <a class="nav-link nav-politics" href="MainPage.do?categoryID=1">정치</a>
  </li>
  <li class="nav-item">
    <a class="nav-link nav-economy" href="MainPage.do?categoryID=2">경제</a>
  </li>
  <li class="nav-item">
    <a class="nav-link nav-tech" href="MainPage.do?categoryID=3">기술</a>
  </li>
  <li class="nav-item">
    <a class="nav-link nav-sports" href="MainPage.do?categoryID=4">스포츠</a>
  </li>
  <li class="nav-item">
    <a class="nav-link nav-entertainment" href="MainPage.do?categoryID=5">연예</a>
  </li>
</ul><hr class="top-hr">
</body>
</html>