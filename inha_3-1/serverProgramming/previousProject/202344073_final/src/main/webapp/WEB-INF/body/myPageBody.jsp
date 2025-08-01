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
	.body-div{
		width: 50%;
		display: flex;
		justify-content: center;
		flex-direction: column; 
		margin: 20px auto 0px auto;
	}
	.head-div{
		display: flex;
		font-size: 35px;
		width: 100%;
		border-bottom: 1px solid #696969;
	}
	.form-div{
		display: flex;
		flex-direction: column; 
		width: 50%;
		margin: 40px auto 0px auto;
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
<div class="body-div" >
	<div class="head-div">
		MyPage
	</div>
	<form class="form-div">
		<input type="hidden" name="pwChange" value="true">
		<div class="form-floating">
		    <input type="text" class="form-control" id="floatingInputGroup1" placeholder="현재 비밀번호" name="user_current_pw"
		    style="border-bottom-left-radius: 0px; border-bottom-right-radius: 0px;">
		    <label for="floatingInputGroup1" style="color: #c5ccd2;">현재 비밀번호</label>
		  </div>
		  <div class="form-floating">
		    <input type="password" class="form-control" id="password1" placeholder="변경할 비밀번호" name="user_pw"
		    style="border-radius: 0px; border-top: none; ">
		    <label for="floatingInputGroup1" style="color: #c5ccd2">변경할 비밀번호</label>
		  </div>
		  <div class="form-floating">
		    <input type="password" class="form-control" id="password2" placeholder="변경할 비밀번호 확인" oninput="PasswordCheck()"
		    style="border-top-left-radius: 0px; border-top-right-radius: 0px; border-top: none;">
		    <label for="floatingInputGroup1" style="color: #c5ccd2">변경할 비밀번호 확인</label>
	    </div>
	    <div style="padding-top: 5px; font-size: 12px;">
	    	<span id="pwText">비밀번호를 입력하세요.</span>
	    </div>
	    <div>
	    	<button class="btn btn-primary" id="submitButton" type="submit" disabled="disabled" style="width: 100%; margin-top: 20px">비밀번호 변경</button>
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