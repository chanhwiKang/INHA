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
#content-container{
    height: 100vh; /* 화면 전체 높이 */
    display: flex;
    justify-content: center; /* 가로 중앙 정렬 */
    align-items: center; /* 세로 중앙 정렬 */
    background-color: #f2f2f2;  
}
#register-container{
	background-color: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
	width: 40%;    
	height: auto;
}
#reg-title{
    display: flex;
    margin-top: 20px;
    justify-content: center;
    font-size: xx-large;
}
#input-container {
    display: flex;
    flex-direction: column;
    align-items: flex-start;
    justify-content: center;
    margin: 0 auto;
    margin-top: 20px;
    width: 50%;
}

#text-div{
	margin-top: 30px;
}
#btn-container{
	margin-top: 30px;
    display: flex;
    justify-content: center;
}
input{
	width: 100%;
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
}
#register-container button {
   padding: 10px;
   background-color: #4CAF50;
   color: white;
   border: none;
   border-radius: 5px;
   font-size: 16px;
}
</style>
<body>
<form action="register" method="get">
<div id="content-container">
	<div id="register-container">
		<div id="reg-title">회원가입</div>
		<div id="input-container">
			<div>아이디</div>
			<div>
				<input type="text" id="userId" name="userID">
    			<button type="button" onclick="checkDuplicate()" id="reg-btn-duple">중복검사</button>
			</div>
			<div id="text-div">비밀번호</div>
			<div><input type="password" name="userPW"></div>
			<div id="text-div">비밀번호 확인</div>
			<div><input type="password"></div>
			<div id="text-div">이름</div>
			<div><input type="text" name="userName"></div>
		</div>
		<div id="btn-container">
			
			<button id="cancleBtn" style="margin-right: 30px">취소</button>
			<button id="registerBtn" type="submit" disabled>회원가입</button>
		</div>
	</div>
</div>
</form>
    <script>
const idList = [
    <% 
        List<String> userIDList = (List<String>) request.getAttribute("idList");
        for (int i = 0; i < userIDList.size(); i++) { 
    %>
        "<%= userIDList.get(i) %>"<%= i < userIDList.size() - 1 ? "," : "" %>
    <% } %>
];

function checkDuplicate() {
    const userIdInput = document.getElementById("userId").value.trim();
    const registerBtn = document.getElementById("registerBtn");

    if (userIdInput === "") {
        alert("아이디를 입력해주세요!");
        registerBtn.disabled = true; // 입력 없으면 버튼 비활성화
        return;
    }

    if (idList.includes(userIdInput)) {
        alert("이미 존재하는 아이디입니다.");
        registerBtn.disabled = true; // 중복 시 버튼 비활성화
    } else {
        alert("사용 가능한 아이디입니다!");
        registerBtn.disabled = false; // 중복 없으면 버튼 활성화
    }
}
</script>
</body>

</html>