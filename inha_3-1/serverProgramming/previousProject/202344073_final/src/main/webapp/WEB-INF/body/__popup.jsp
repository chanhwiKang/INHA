<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
연애 페이지
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Popup Example</title>
<style>
  /* 아이콘 및 팝업의 기본 스타일 */
  .icon {
    display: inline-block;
    font-size: 24px;
    cursor: pointer;
    position: relative;
  }
  .popup {
    display: none; /* 처음엔 숨김 */
    position: absolute;
    top: 30px; /* 아이콘 아래쪽에 배치 */
    left: 50%;
    transform: translateX(-50%);
    width: 120px;
    padding: 10px;
    background-color: #333;
    color: #fff;
    border-radius: 5px;
    font-size: 14px;
    z-index: 10;
    text-align: center;
  }
  .icon.active .popup {
    display: block; /* active 상태일 때 팝업 표시 */
  }
</style>
</head>
<body>

<!-- 아이콘 및 팝업 구조 -->
<div class="icon" onclick="togglePopup(this)">
  <span>🔔</span> <!-- 아이콘 -->
  <div class="popup">팝업 내용</div>
</div>

<script>
  // 팝업을 열고 닫는 함수
  function togglePopup(element) {
    element.classList.toggle("active"); // 'active' 클래스를 토글
  }
</script>

</body>
</html>
</body>
</html>