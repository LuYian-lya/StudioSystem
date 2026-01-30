<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.studio.entity.User,com.studio.entity.Attendance,java.text.SimpleDateFormat"%>
<%
	User loginUser = (User) session.getAttribute("user");
    if (loginUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    List<Attendance> attendanceList = (List<Attendance>) request.getAttribute("attendanceList");
    List<User> userList = (List<User>) request.getAttribute("userList");
    SimpleDateFormat timeSdf = new SimpleDateFormat("HH:mm");
    SimpleDateFormat dateSdf = new SimpleDateFormat("yyyy-MM-dd");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>工作室人员管理系统-考勤管理</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="main-container">
		<jsp:include page="header.jsp" />

		<div class="content">
			<h2 class="page-title">📅 考勤管理</h2>

			<div class="card">
				<button class="btn btn-primary" onclick="showAddModal()">➕
					添加考勤记录</button>

				<div class="table-container">
					<table>
						<thead>
							<tr>
								<th>ID</th>
								<th>员工姓名</th>
								<th>日期</th>
								<th>签到时间</th>
								<th>签退时间</th>
								<th>状态</th>
								<th>操作</th>
							</tr>
						</thead>
						<tbody>
							<%
								if (attendanceList != null && !attendanceList.isEmpty()) {
							                                for (Attendance attendance : attendanceList) {
							%>
							<tr>
								<td><%=attendance.getId()%></td>
								<td><%=attendance.getUserName() != null ? attendance.getUserName() : "未知"%></td>
								<td><%=dateSdf.format(attendance.getDate())%></td>
								<td><%=attendance.getCheckInTime() != null ? timeSdf.format(attendance.getCheckInTime()) : "-"%></td>
								<td><%=attendance.getCheckOutTime() != null ? timeSdf.format(attendance.getCheckOutTime()) : "-"%></td>
								<td>
									<%
										if ("正常".equals(attendance.getStatus())) {
									%> <span
									style="color: #28a745; font-weight: bold;">✓ <%=attendance.getStatus()%></span>
									<%
										} else if ("迟到".equals(attendance.getStatus())) {
									%> <span
									style="color: #ffc107; font-weight: bold;">⚠ <%=attendance.getStatus()%></span>
									<%
										} else if ("早退".equals(attendance.getStatus())) {
									%> <span
									style="color: #ff9800; font-weight: bold;">⏰ <%=attendance.getStatus()%></span>
									<%
										} else if ("缺勤".equals(attendance.getStatus())) {
									%> <span
									style="color: #dc3545; font-weight: bold;">✗ <%=attendance.getStatus()%></span>
									<%
										} else {
									%> <span style="font-weight: bold;"><%=attendance.getStatus()%></span>
									<%
										}
									%>
								</td>
								<td>
									<button class="btn btn-warning btn-sm"
										onclick="editAttendance(<%=attendance.getId()%>)">编辑</button>
									<button class="btn btn-danger btn-sm"
										onclick="deleteAttendance(<%=attendance.getId()%>)">删除</button>
								</td>
							</tr>
							<%
								}
							                            } else {
							%>
							<tr>
								<td colspan="7"
									style="text-align: center; padding: 30px; color: #999;">暂无考勤数据</td>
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
	<!-- 添加/编辑考勤模态框 -->
	<div id="attendanceModal" class="modal">
		<div class="modal-content">
			<div class="modal-header">
				<h3 id="modalTitle">添加考勤记录</h3>
				<span class="close" onclick="closeModal()">&times;</span>
			</div>
			<div class="modal-body">
				<form id="attendanceForm">
					<input type="hidden" id="attendanceId" name="id">
					<div class="form-row">
						<div class="form-group">
							<label for="userId">员工 *</label> <select id="userId"
								name="userId" required>
								<option value="">请选择员工</option>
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
						<div class="form-group">
							<label for="date">日期 *</label> <input type="date" id="date"
								name="date" required>
						</div>
					</div>
					<div class="form-row">
						<div class="form-group">
							<label for="checkInTime">签到时间 *</label> <input type="time"
								id="checkInTime" name="checkInTime" required>
						</div>
						<div class="form-group">
							<label for="checkOutTime">签退时间</label> <input type="time"
								id="checkOutTime" name="checkOutTime">
						</div>
					</div>
					<div class="form-row full">
						<div class="form-group">
							<label for="status">状态 *</label> <select id="status"
								name="status" required>
								<option value="正常">正常</option>
								<option value="迟到">迟到</option>
								<option value="早退">早退</option>
								<option value="缺勤">缺勤</option>
								<option value="请假">请假</option>
							</select>
						</div>
					</div>
				</form>
			</div>
			<div class="modal-footer">
				<button class="btn btn-success" onclick="saveAttendance()">保存</button>
				<button class="btn btn-danger" onclick="closeModal()">取消</button>
			</div>
		</div>
	</div>
	<script>
        var contextPath = '${pageContext.request.contextPath}';
        
        // 设置当前页面导航高亮
        document.addEventListener('DOMContentLoaded', function() {
            var navItems = document.querySelectorAll('.nav-item');
            navItems[2].classList.add('active');
        });
        
        function showAddModal() {
            document.getElementById('modalTitle').innerText = '添加考勤记录';
            document.getElementById('attendanceForm').reset();
            document.getElementById('attendanceId').value = '';
            // 设置默认日期为今天
            var today = new Date();
            var dd = String(today.getDate());
            var mm = String(today.getMonth() + 1);
            var yyyy = today.getFullYear();
            if (dd.length < 2) dd = '0' + dd;
            if (mm.length < 2) mm = '0' + mm;
            document.getElementById('date').value = yyyy + '-' + mm + '-' + dd;
            document.getElementById('attendanceModal').style.display = 'block';
        }
        
        function editAttendance(id) {
            document.getElementById('modalTitle').innerText = '编辑考勤记录';
            
            var xhr = new XMLHttpRequest();
            xhr.open('GET', contextPath + '/attendance?action=get&id=' + id, true);
            xhr.onreadystatechange = function() {
                if (xhr.readyState === 4) {
                    if(xhr.status === 200) {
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
            if (confirm('确定要删除该记录吗？')) {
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