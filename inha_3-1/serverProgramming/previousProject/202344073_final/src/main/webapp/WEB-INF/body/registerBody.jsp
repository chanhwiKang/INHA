<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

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
	.register-div{
		display: flex;	
        flex-direction: column;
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
	      <h1 class="modal-title fs-5" id="exampleModalLabel">알림</h1>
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
	<form class="register-div" action="Register.do" method="post">
	<input type="hidden" name="register" value="true">
		<div style="font-size: 14px;">
			<div class="form-check form-check-inline">
			  <input class="form-check-input" type="radio" name="inlineRadioOptions" id="inlineRadio1" value="normal" checked="checked">
			  <label class="form-check-label" for="inlineRadio1">일반 회원가입</label>
			</div>
			<div class="form-check form-check-inline">
			  <input class="form-check-input" type="radio" name="inlineRadioOptions" id="inlineRadio2" value="newsman">
			  <label class="form-check-label" for="inlineRadio2">기자 회원가입</label>
			</div>
		</div>
		<div class="form-floating">
		    <input type="text" class="form-control" id="floatingInputGroup1" placeholder="아이디" name="user_id"
		    style="border-bottom-left-radius: 0px; border-bottom-right-radius: 0px;">
		    <label for="floatingInputGroup1" style="color: #c5ccd2;">아이디</label>
		  </div>
		  <div class="form-floating">
		    <input type="password" class="form-control" id="password1" placeholder="비밀번호" name="user_pw"
		    style="border-radius: 0px; border-top: none; ">
		    <label for="floatingInputGroup1" style="color: #c5ccd2">비밀번호</label>
		  </div>
		  <div class="form-floating">
		    <input type="password" class="form-control" id="password2" placeholder="비밀번호 확인" oninput="PasswordCheck()"
		    style="border-top-left-radius: 0px; border-top-right-radius: 0px; border-top: none;">
		    <label for="floatingInputGroup1" style="color: #c5ccd2">비밀번호 확인</label>
	    </div>
	    <div style="padding-top: 5px; font-size: 12px;">
	    	<span id="pwText">비밀번호를 입력하세요.</span>
	    </div>
	    <div>
	    	<button class="btn btn-primary" id="submitButton" type="submit" disabled="disabled" style="width: 100%; margin-top: 20px">회원가입</button>
	    </div>
    </form>
</div>
<script type="text/javascript">
function PasswordCheck() {
    var p1 = document.getElementById('password1').value;
    var p2 = document.getElementById('password2').value;
    var pwText = document.getElementById('pwText');
    var submitButton = document.getElementById('submitButton');
    
    if (p1 === p2 && p1 !== "") {
        pwText.textContent = '비밀번호 일치';
        pwText.style.color = 'green';
        submitButton.disabled = false;
    } else {
        pwText.textContent = '비밀번호 불일치';
        pwText.style.color = 'red';
        submitButton.disabled = true;
    }
}

window.onload = function() {
    if (${not empty message}) {
        const modal = new bootstrap.Modal(document.getElementById('exampleModal'));
        modal.show();
    }
};
</script>
</body>
</html>