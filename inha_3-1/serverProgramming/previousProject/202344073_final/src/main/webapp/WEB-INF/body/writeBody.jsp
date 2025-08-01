<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix = "c"%>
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
		display: flex;
		width: 50%;
		margin: 50px auto 0 auto;
		flex-direction: column;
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
<form class="body-div" action="RegisterArticle.do" method="post" enctype="multipart/form-data">
	<div style="display: flex; margin: 0 auto; width: 100%">
		<div class="input-group mb-3" style="width: 18%;">
		  <select class="form-select" name="inputGroupSelect02">
		    <option selected value="9">카테고리</option>
		    <option value="1">정치</option>
		    <option value="2">경제</option>
		    <option value="3">기술</option>
		    <option value="4">스포츠</option>
		    <option value="5">연애</option>
		  </select>
		</div>
		<div style="width: 82%;">
		  <input type="text" name="title" class="form-control" placeholder="기사 제목을 입력해주세오." aria-label="Recipient's username" aria-describedby="basic-addon2">
		</div>
	</div>
	<div>
		<hr>
	</div>
	<div style="width: 100%">
		<textarea name="text" rows="20" style="width: 100%;"></textarea>
	</div>
	<div>
	<div class="input-group mb-3">
	  <input type="file" class="form-control" name="inputGroupFile03" aria-describedby="inputGroupFileAddon03" aria-label="Upload">
	</div>
	</div>
	<div style="display: flex; justify-content: flex-end;">
		<button type="submit" class="btn btn-outline-primary">기사 작성</button>
	</div>
</form>
</body>
<script type="text/javascript">
window.onload = function() {
    if (${not empty message}) {
        const modal = new bootstrap.Modal(document.getElementById('exampleModal'));
        modal.show();
    }
};
</script>
</html>