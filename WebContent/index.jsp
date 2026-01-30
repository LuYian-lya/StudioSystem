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
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>工作室人员管理系统-首页</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="main-container">
		<jsp:include page="header.jsp" />

		<div class="content">
			<div class="welcome-card">
				<h2>
					欢迎回来，<%=loginUser.getName()%>！
				</h2>
				<p>今天也是充满活力的一天，让我们一起努力工作吧！</p>
			</div>

			<div class="stats-grid">
				<div class="stat-card">
					<h4>任务管理</h4>
					<div class="stat-value">Tasks</div>
					<p style="margin-top: 10px; color: #666;">管理工作室所有任务</p>
					<a href="${pageContext.request.contextPath}/task?action=list"
						class="btn btn-primary" style="margin-top: 15px;">进入管理</a>
				</div>

				<div class="stat-card">
					<h4>考勤管理</h4>
					<div class="stat-value">Attend</div>
					<p style="margin-top: 10px; color: #666;">记录和查看考勤信息</p>
					<a href="${pageContext.request.contextPath}/attendance?action=list"
						class="btn btn-primary" style="margin-top: 15px;">进入管理</a>
				</div>

				<div class="stat-card">
					<h4>用户管理</h4>
					<div class="stat-value">Users</div>
					<p style="margin-top: 10px; color: #666;">管理工作室成员信息</p>
					<a href="${pageContext.request.contextPath}/user?action=list"
						class="btn btn-primary" style="margin-top: 15px;">进入管理</a>
				</div>
			</div>

			<div class="card">
				<h3>系统公告</h3>
				<p style="line-height: 1.8; color: #666;">
					欢迎使用工作室人员管理系统！本系统提供任务管理、考勤管理和用户管理等功能，
					帮助您更好地管理工作室的日常运营。如有任何问题，请联系系统管理员。</p>
			</div>

			<div class="card">
				<h3>快速入门</h3>
				<ul style="line-height: 2; color: #666; padding-left: 25px;">
					<li>通过顶部导航栏可以快速访问各个功能模块</li>
					<li>在任务管理中可以创建、编辑和删除任务</li>
					<li>在考勤管理中可以记录和查看考勤信息</li>
					<li>在用户管理中可以管理工作室成员</li>
					<li>点击右上角可以退出登录</li>
				</ul>
			</div>
		</div>

		<jsp:include page="footer.jsp" />
	</div>

	<script>
		// 设置当前页面导航高亮
		document.addEventListener('DOMContentLoaded', function() {
			const
			navItems = document.querySelectorAll('.nav-item');
			navItems[0].classList.add('active');
		});
	</script>
</body>
</html>