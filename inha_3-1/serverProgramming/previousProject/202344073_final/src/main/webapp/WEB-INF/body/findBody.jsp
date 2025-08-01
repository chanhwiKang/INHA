<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<title>비밀번호 찾기</title>
</head>
<style>
	.pannel-div{
		margin: 120px auto;
		display: flex;
		justify-content: center;
		border: 1px solid #888;
        border-radius: 13px;
        width: 350px;
        padding: 20px;
        background-color: #f9f9f9;
	}
	.login-div{
		display: flex;
		justify-content:center;
		flex-direction: column;
		width: 300px;
		padding: 24px;
	}
	.form-control:focus {
	    border-color: #007bff; /* 포커스 시 테두리 색 변경 */
	    box-shadow: 0 0 5px rgba(0, 123, 255, 0.5); /* 파란색 글로우 효과 */
	    outline: none; /* 기본 아웃라인 제거 */
	}
</style>
<body>
	<c:if test="${not empty message}">
        <div class="modal fade" id="exampleModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
		  <div class="modal-dialog">
		    <div class="modal-content">
		      <div class="modal-header">
		        <h1 class="modal-title fs-5" id="exampleModalLabel">비밀번호 찾기</h1>
		        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
		      </div>
		      <div class="modal-body">
		        ${message }
		      </div>
		      <div class="modal-footer">
		        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
		      </div>
		    </div>
		  </div>
		</div>
    </c:if>
<div class="pannel-div">
	<form class="login-div" action="Find.do" method="post">
	  <input type="hidden" name="tryfind" value="true">
	  <div style="font-size: 15px; display: flex; justify-content: center; font-weight: bold; padding-bottom: 15px;">
		  찾고자하는 아이디를 입력해주세요.
	  </div>
	  <div class="form-floating">
	    <input type="text" class="form-control" name="id" id="floatingInputGroup1" placeholder="아이디" 
	    style="border-bottom-left-radius: 0px; border-bottom-right-radius: 0px;">
	    <label for="floatingInputGroup1" style="color: #c5ccd2;">아이디</label>
	  </div>
	  <div>
	  	<button class="btn btn-primary" type="submit" style="width: 100%; margin-top: 20px">비밀번호 찾기</button>
	  </div>
	</form>
</div>
</body>
<script>
    window.onload = function() {
        if (${not empty message}) {
            const modal = new bootstrap.Modal(document.getElementById('exampleModal'));
            modal.show();
        }
    };
</script>

</html>