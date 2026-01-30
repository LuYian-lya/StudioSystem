<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>工作室人员管理系统-登录</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="login-container">
		<div class="login-box">
			<h2>工作室管理系统</h2>

			<%
				if (request.getAttribute("error") != null) {
			%>
			<div class="error-message">
				<%=request.getAttribute("error")%>
			</div>
			<%
				}
			%>

			<form action="${pageContext.request.contextPath}/login" method="post">
				<div class="form-group">
					<label for="username">用户名</label> <input type="text" id="username"
						name="username" required placeholder="请输入用户名">
				</div>

				<div class="form-group">
					<label for="password">密码</label> <input type="password"
						id="password" name="password" required placeholder="请输入密码">
				</div>

				<button type="submit" class="btn-login">登录</button>
			</form>
		</div>
	</div>
</body>
</html>