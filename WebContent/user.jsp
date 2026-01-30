<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.studio.entity.User"%>
<%
	User loginUser = (User) session.getAttribute("user");
    if (loginUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    List<User> userList = (List<User>) request.getAttribute("userList");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>工作室人员管理系统-用户管理</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="main-container">
		<jsp:include page="header.jsp" />

		<div class="content">
			<h2 class="page-title">👥 用户管理</h2>

			<div class="card">
				<button class="btn btn-primary" onclick="showAddModal()">➕
					添加用户</button>

				<div class="table-container">
					<table>
						<thead>
							<tr>
								<th>ID</th>
								<th>用户名</th>
								<th>姓名</th>
								<th>职位</th>
								<th>操作</th>
							</tr>
						</thead>
						<tbody>
							<%
								if (userList != null && !userList.isEmpty()) {
							                                for (User user : userList) {
							%>
							<tr>
								<td><%=user.getId()%></td>
								<td><%=user.getUsername()%></td>
								<td><%=user.getName()%></td>
								<td><%=user.getRole()%></td>
								<td>
									<button class="btn btn-warning btn-sm"
										onclick="editUser(<%=user.getId()%>)">编辑</button>
									<button class="btn btn-danger btn-sm"
										onclick="deleteUser(<%=user.getId()%>)">删除</button>
								</td>
							</tr>
							<%
								}
							                            } else {
							%>
							<tr>
								<td colspan="5"
									style="text-align: center; padding: 30px; color: #999;">暂无用户数据</td>
							</tr>
							<%
								}
							%>
						</tbody>
					</table>
				</div>
			</div>
		</div>

		<jsp:include page="footer.jsp" />
	</div>
	<!-- 添加/编辑用户模态框 -->
	<div id="userModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 id="modalTitle">添加用户</h3>
				<span class="close" onclick="closeModal()">&times;</span>
			</div>
			<div class="modal-body">
				<form id="userForm">
					<input type="hidden" id="userId" name="id">
					<div class="form-row">
						<div class="form-group">
							<label for="username">用户名 *</label> <input type="text"
								id="username" name="username" required>
						</div>
						<div class="form-group">
							<label for="password">密码 *</label> <input type="password"
								id="password" name="password" required>
						</div>
					</div>
					<div class="form-row">
						<div class="form-group">
							<label for="name">姓名 *</label> <input type="text" id="name"
								name="name" required>
						</div>
						<div class="form-group">
							<label for="role">职位 *</label> <input type="text" id="role"
								name="role" required placeholder="如：开发工程师">
						</div>
					</div>
				</form>
			</div>
			<div class="modal-footer">
				<button class="btn btn-success" onclick="saveUser()">保存</button>
				<button class="btn btn-danger" onclick="closeModal()">取消</button>
			</div>
		</div>
	</div>
	<script>
        var contextPath = '${pageContext.request.contextPath}';
        
        // 设置当前页面导航高亮
        document.addEventListener('DOMContentLoaded', function() {
            var navItems = document.querySelectorAll('.nav-item');
            navItems[3].classList.add('active');
        });
        
        function showAddModal() {
            document.getElementById('modalTitle').innerText = '添加用户';
            document.getElementById('userForm').reset();
            document.getElementById('userId').value = '';
            document.getElementById('userModal').style.display = 'block';
        }
        
        function editUser(id) {
            document.getElementById('modalTitle').innerText = '编辑用户';
            
            var xhr = new XMLHttpRequest();
            xhr.open('GET', contextPath + '/user?action=get&id=' + id, true);
            xhr.onreadystatechange = function() {
                if (xhr.readyState === 4) {
                    if (xhr.status === 200) {
                        var text = xhr.responseText;
                        if (text.indexOf('error') === 0) {
                            alert(text.substring(6));
                            return;
                        }
                        var user = JSON.parse(text);
                        document.getElementById('userId').value = user.id;
                        document.getElementById('username').value = user.username;
                        document.getElementById('password').value = user.password;
                        document.getElementById('name').value = user.name;
                        document.getElementById('role').value = user.role;
                        document.getElementById('userModal').style.display = 'block';
                    } else {
                        alert('获取用户信息失败');
                    }
                }
            };
            xhr.send();
        }
        
        function saveUser() {
            var form = document.getElementById('userForm');
            var formData = new FormData(form);
            var userId = document.getElementById('userId').value;
            
            if (userId) {
                formData.append('action', 'update');
            } else {
                formData.append('action', 'add');
            }
            
            var xhr = new XMLHttpRequest();
            xhr.open('POST', contextPath + '/user', true);
            xhr.onreadystatechange = function() {
                if (xhr.readyState === 4) {
                    if (xhr.status === 200) {
                        var text = xhr.responseText;
                        if (text === 'success') {
                            alert(userId ? '更新成功！' : '添加成功！');
                            closeModal();
                            location.reload();
                        } else {
                            alert(text.indexOf('error:') === 0 ? text.substring(6) : text);
                        }
                    } else {
                        alert('操作失败');
                    }
                }
            };
            xhr.send(formData);
        }
        
        function deleteUser(id) {
            if (confirm('确定要删除该用户吗？')) {
                var xhr = new XMLHttpRequest();
                xhr.open('GET', contextPath + '/user?action=delete&id=' + id, true);
                xhr.onreadystatechange = function() {
                    if (xhr.readyState === 4) {
                        if (xhr.status === 200) {
                            var text = xhr.responseText;
                            if (text === 'success') {
                                alert('删除成功！');
                                location.reload();
                            } else {
                                alert(text.indexOf('error:') === 0 ? text.substring(6) : text);
                            }
                        } else {
                            alert('删除失败');
                        }
                    }
                };
                xhr.send();
            }
        }
        
        function closeModal() {
            document.getElementById('userModal').style.display = 'none';
        }
        
        // 点击模态框外部关闭
        window.onclick = function(event) {
            var modal = document.getElementById('userModal');
            if (event.target == modal) {
                closeModal();
            }
        }
    </script>
</body>
</html>