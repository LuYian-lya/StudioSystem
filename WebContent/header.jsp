<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.studio.entity.User"%>
<%
	User loginUser = (User) session.getAttribute("user");
	if (loginUser == null) {
		response.sendRedirect(request.getContextPath() + "/login.jsp");
		return;
	}
%>
<div class="header">
	<div class="header-content">
		<h1>工作室管理系统</h1>
		<div class="user-info">
			<span>欢迎，<strong><%=loginUser.getName()%></strong> (<%=loginUser.getRole()%>)
			</span> <a href="${pageContext.request.contextPath}/logout"
				class="btn-logout">退出登录</a>
		</div>
	</div>
</div>

<div class="navbar">
	<div class="navbar-content">
		<a href="${pageContext.request.contextPath}/index.jsp"
			class="nav-item">首页</a> <a
			href="${pageContext.request.contextPath}/task?action=list"
			class="nav-item">任务管理</a> <a
			href="${pageContext.request.contextPath}/attendance?action=list"
			class="nav-item">考勤管理</a> <a
			href="${pageContext.request.contextPath}/user?action=list"
			class="nav-item">用户管理</a>
	</div>
</div>