<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/module/top.jsp" %>
<%@ include file="/WEB-INF/body/mainBody.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Main Page</title>
</head>

<body>
<c:if test="${categoryID == 0 }">
<style>
	.nav-main{
    border-bottom-color: currentcolor !important;
}
</style>
</c:if>
<c:if test="${categoryID == 1 }">
<style>
	.nav-politics{
    border-bottom-color: currentcolor !important;
}
</style>
</c:if>
<c:if test="${categoryID == 2 }">
<style>
	.nav-economy{
    border-bottom-color: currentcolor !important;
}
</style>
</c:if>
<c:if test="${categoryID == 3 }">
<style>
	.nav-tech{
    border-bottom-color: currentcolor !important;
}
</style>
</c:if>
<c:if test="${categoryID == 4 }">
<style>
	.nav-sports{
    border-bottom-color: currentcolor !important;
}
</style>
</c:if>
<c:if test="${categoryID == 5 }">
<style>
	.nav-entertainment{
    border-bottom-color: currentcolor !important;
}
</style>
</c:if>
</body>
</html>