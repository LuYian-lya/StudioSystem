<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.studio.entity.User,com.studio.entity.Task,java.text.SimpleDateFormat"%>
<%
	User loginUser = (User) session.getAttribute("user");
    if (loginUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    List<Task> taskList = (List<Task>) request.getAttribute("taskList");
    List<User> userList = (List<User>) request.getAttribute("userList");
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>工作室人员管理系统-任务管理</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="main-container">
		<jsp:include page="header.jsp" />

		<div class="content">
			<h2 class="page-title">📋 任务管理</h2>

			<div class="card">
				<button class="btn btn-primary" onclick="showAddModal()">➕
					添加任务</button>

				<div class="table-container">
					<table>
						<thead>
							<tr>
								<th>ID</th>
								<th>任务时间</th>
								<th>负责人</th>
								<th>进度</th>
								<th>开始时间</th>
								<th>结束时间</th>
								<th>状态</th>
								<th>操作</th>
							</tr>
						</thead>
						<tbody>
							<%
								if (taskList != null && !taskList.isEmpty()) {
							                                for (Task task : taskList) {
							%>
							<tr>
								<td><%=task.getId()%></td>
								<td><%=task.getTaskTime()%></td>
								<td><%=task.getUserName() != null ? task.getUserName() : "未分配"%></td>
								<td><%=task.getProgress()%></td>
								<td><%=sdf.format(task.getStartTime())%></td>
								<td><%=sdf.format(task.getEndTime())%></td>
								<td>
									<%
										if ("进行中".equals(task.getStatus())) {
									%> <span
									style="color: #ffc107; font-weight: bold;">⏳ <%=task.getStatus()%></span>
									<%
										} else if ("已完成".equals(task.getStatus())) {
									%> <span
									style="color: #28a745; font-weight: bold;">✓ <%=task.getStatus()%></span>
									<%
										} else {
									%> <span style="color: #dc3545; font-weight: bold;">📌
										<%=task.getStatus()%></span> <%
 	}
 %>
								</td>
								<td>
									<button class="btn btn-warning btn-sm"
										onclick="editTask(<%=task.getId()%>)">编辑</button>
									<button class="btn btn-danger btn-sm"
										onclick="deleteTask(<%=task.getId()%>)">删除</button>
								</td>
							</tr>
							<%
								}
							                            } else {
							%>
							<tr>
								<td colspan="8"
									style="text-align: center; padding: 30px; color: #999;">暂无任务数据</td>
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
	<!-- 添加/编辑任务模态框 -->
	<div id="taskModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 id="modalTitle">添加任务</h3>
				<span class="close" onclick="closeModal()">&times;</span>
			</div>
			<div class="modal-body">
				<form id="taskForm">
					<input type="hidden" id="taskId" name="id">
					<div class="form-row">
						<div class="form-group">
							<label for="taskTime">任务时间 *</label> <input type="text"
								id="taskTime" name="taskTime" required placeholder="如：2025年第一季度">
						</div>
						<div class="form-group">
							<label for="userId">负责人 *</label> <select id="userId"
								name="userId" required>
								<option value="">请选择负责人</option>
								<%
									if (userList != null) {
								                                    for (User user : userList) {
								%>
								<option value="<%=user.getId()%>"><%=user.getName()%>
									-
									<%=user.getRole()%></option>
								<%
									}
								                                }
								%>
							</select>
						</div>
					</div>
					<div class="form-row full">
						<div class="form-group">
							<label for="progress">进度 *</label> <input type="text"
								id="progress" name="progress" required placeholder="如：50%">
						</div>
					</div>
					<div class="form-row">
						<div class="form-group">
							<label for="startTime">开始时间 *</label> <input
								type="datetime-local" id="startTime" name="startTime" required>
						</div>
						<div class="form-group">
							<label for="endTime">结束时间 *</label> <input type="datetime-local"
								id="endTime" name="endTime" required>
						</div>
					</div>
					<div class="form-row full">
						<div class="form-group">
							<label for="status">状态 *</label> <select id="status"
								name="status" required>
								<option value="未开始">未开始</option>
								<option value="进行中">进行中</option>
								<option value="已完成">已完成</option>
								<option value="已取消">已取消</option>
							</select>
						</div>
					</div>
				</form>
			</div>
			<div class="modal-footer">
				<button class="btn btn-success" onclick="saveTask()">保存</button>
				<button class="btn btn-danger" onclick="closeModal()">取消</button>
			</div>
		</div>
	</div>
	<script>
        var contextPath = '${pageContext.request.contextPath}';
        
        // 设置当前页面导航高亮
        document.addEventListener('DOMContentLoaded', function() {
            var navItems = document.querySelectorAll('.nav-item');
            navItems[1].classList.add('active');
        });
        
        function showAddModal() {
            document.getElementById('modalTitle').innerText = '添加任务';
            document.getElementById('taskForm').reset();
            document.getElementById('taskId').value = '';
            document.getElementById('taskModal').style.display = 'block';
        }
        
        function editTask(id) {
            document.getElementById('modalTitle').innerText = '编辑任务';
            
            var xhr = new XMLHttpRequest();
            xhr.open('GET', contextPath + '/task?action=get&id=' + id, true);
            xhr.onreadystatechange = function() {
                if (xhr.readyState === 4) {
                    if (xhr.status === 200) {
                        var text = xhr.responseText;
                        if (text.indexOf('error') === 0) {
                            alert(text.substring(6));
                            return;
                        }
                        var task = JSON.parse(text);
                        document.getElementById('taskId').value = task.id;
                        document.getElementById('taskTime').value = task.taskTime;
                        document.getElementById('userId').value = task.userId;
                        document.getElementById('progress').value = task.progress;
                        document.getElementById('startTime').value = task.startTime;
                        document.getElementById('endTime').value = task.endTime;
                        document.getElementById('status').value = task.status;
                        document.getElementById('taskModal').style.display = 'block';
                    } else {
                        alert('获取任务信息失败');
                    }
                }
            };
            xhr.send();
        }
        
        function saveTask() {
            var form = document.getElementById('taskForm');
            var formData = new FormData(form);
            var taskId = document.getElementById('taskId').value;
            
            if (taskId) {
                formData.append('action', 'update');
            } else {
                formData.append('action', 'add');
            }
            
            var xhr = new XMLHttpRequest();
            xhr.open('POST', contextPath + '/task', true);
            xhr.onreadystatechange = function() {
                if (xhr.readyState === 4) {
                    if (xhr.status === 200) {
                        var text = xhr.responseText;
                        if (text === 'success') {
                            alert(taskId ? '更新成功！' : '添加成功！');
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
        
        function deleteTask(id) {
            if (confirm('确定要删除该任务吗？')) {
                var xhr = new XMLHttpRequest();
                xhr.open('GET', contextPath + '/task?action=delete&id=' + id, true);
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
            document.getElementById('taskModal').style.display = 'none';
        }
        
        // 点击模态框外部关闭
        window.onclick = function(event) {
            var modal = document.getElementById('taskModal');
            if (event.target == modal) {
                closeModal();
            }
        }
    </script>
</body>
</html>