package com.studio.servlet;

import com.studio.dao.AttendanceDao;
import com.studio.dao.UserDao;
import com.studio.entity.Attendance;
import com.studio.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

@WebServlet("/attendance")
public class AttendanceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AttendanceDao attendanceDao = new AttendanceDao();
	private UserDao userDao = new UserDao();

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		String action = request.getParameter("action");

		if (action == null || action.equals("list")) {
			listAttendances(request, response);
		} else if (action.equals("delete")) {
			deleteAttendance(request, response);
		} else if (action.equals("get")) {
			getAttendance(request, response);
		}
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		String action = request.getParameter("action");

		if (action.equals("add")) {
			addAttendance(request, response);
		} else if (action.equals("update")) {
			updateAttendance(request, response);
		}
	}

	/**
	 * 查询所有考勤记录
	 */
	private void listAttendances(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		List<Attendance> attendanceList = attendanceDao.findAll();
		List<User> userList = userDao.findAll();
		request.setAttribute("attendanceList", attendanceList);
		request.setAttribute("userList", userList);
		request.getRequestDispatcher("/attendance.jsp").forward(request,
				response);
	}

	/**
	 * 添加考勤记录
	 */
	private void addAttendance(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String userIdStr = request.getParameter("userId");
		String checkInTimeStr = request.getParameter("checkInTime");
		String checkOutTimeStr = request.getParameter("checkOutTime");
		String dateStr = request.getParameter("date");
		String status = request.getParameter("status");

		// 验证必填字段
		if (userIdStr == null || userIdStr.trim().isEmpty()
				|| checkInTimeStr == null || checkInTimeStr.trim().isEmpty()
				|| dateStr == null || dateStr.trim().isEmpty()
				|| status == null || status.trim().isEmpty()) {
			response.getWriter().write("error:必填字段不能为空");
			return;
		}
		try {
			SimpleDateFormat timeSdf = new SimpleDateFormat("HH:mm");
			SimpleDateFormat dateSdf = new SimpleDateFormat("yyyy-MM-dd");

			// 解析签到时间
			java.util.Date checkInDate = timeSdf.parse(checkInTimeStr);
			Time checkInTime = new Time(checkInDate.getTime());

			// 解析签退时间（可选）
			Time checkOutTime = null;
			if (checkOutTimeStr != null && !checkOutTimeStr.trim().isEmpty()) {
				java.util.Date checkOutDate = timeSdf.parse(checkOutTimeStr);
				checkOutTime = new Time(checkOutDate.getTime());
			}

			// 解析日期
			java.util.Date utilDate = dateSdf.parse(dateStr);
			Date date = new Date(utilDate.getTime());

			// 创建考勤对象
			Attendance attendance = new Attendance();
			attendance.setUserId(Integer.parseInt(userIdStr));
			attendance.setCheckInTime(checkInTime);
			attendance.setCheckOutTime(checkOutTime);
			attendance.setDate(date);
			attendance.setStatus(status.trim());

			// 保存到数据库
			boolean result = attendanceDao.add(attendance);

			if (result) {
				response.getWriter().write("success");
			} else {
				response.getWriter().write("error:添加失败");
			}
		} catch (ParseException e) {
			response.getWriter().write("error:日期时间格式错误");
			e.printStackTrace();
		} catch (NumberFormatException e) {
			response.getWriter().write("error:用户ID格式错误");
			e.printStackTrace();
		} catch (Exception e) {
			response.getWriter().write("error:添加失败");
			e.printStackTrace();
		}
	}

	/**
	 * 更新考勤记录
	 */
	private void updateAttendance(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");
		String userIdStr = request.getParameter("userId");
		String checkInTimeStr = request.getParameter("checkInTime");
		String checkOutTimeStr = request.getParameter("checkOutTime");
		String dateStr = request.getParameter("date");
		String status = request.getParameter("status");

		// 验证必填字段
		if (idStr == null || userIdStr == null || userIdStr.trim().isEmpty()
				|| checkInTimeStr == null || checkInTimeStr.trim().isEmpty()
				|| dateStr == null || dateStr.trim().isEmpty()
				|| status == null || status.trim().isEmpty()) {
			response.getWriter().write("error:必填字段不能为空");
			return;
		}

		try {
			SimpleDateFormat timeSdf = new SimpleDateFormat("HH:mm");
			SimpleDateFormat dateSdf = new SimpleDateFormat("yyyy-MM-dd");

			// 解析签到时间
			java.util.Date checkInDate = timeSdf.parse(checkInTimeStr);
			Time checkInTime = new Time(checkInDate.getTime());

			// 解析签退时间（可选）
			Time checkOutTime = null;
			if (checkOutTimeStr != null && !checkOutTimeStr.trim().isEmpty()) {
				java.util.Date checkOutDate = timeSdf.parse(checkOutTimeStr);
				checkOutTime = new Time(checkOutDate.getTime());
			}

			// 解析日期
			java.util.Date utilDate = dateSdf.parse(dateStr);
			Date date = new Date(utilDate.getTime());

			// 创建考勤对象
			Attendance attendance = new Attendance();
			attendance.setId(Integer.parseInt(idStr));
			attendance.setUserId(Integer.parseInt(userIdStr));
			attendance.setCheckInTime(checkInTime);
			attendance.setCheckOutTime(checkOutTime);
			attendance.setDate(date);
			attendance.setStatus(status.trim());

			// 更新数据库
			boolean result = attendanceDao.update(attendance);

			if (result) {
				response.getWriter().write("success");
			} else {
				response.getWriter().write("error:更新失败");
			}
		} catch (ParseException e) {
			response.getWriter().write("error:日期时间格式错误");
			e.printStackTrace();
		} catch (NumberFormatException e) {
			response.getWriter().write("error:ID格式错误");
			e.printStackTrace();
		} catch (Exception e) {
			response.getWriter().write("error:更新失败");
			e.printStackTrace();
		}
	}

	/**
	 * 删除考勤记录
	 */
	private void deleteAttendance(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");

		if (idStr != null && !idStr.trim().isEmpty()) {
			try {
				Integer id = Integer.parseInt(idStr);
				boolean result = attendanceDao.delete(id);

				if (result) {
					response.getWriter().write("success");
				} else {
					response.getWriter().write("error:删除失败");
				}
			} catch (NumberFormatException e) {
				response.getWriter().write("error:ID格式错误");
				e.printStackTrace();
			} catch (Exception e) {
				response.getWriter().write("error:删除失败");
				e.printStackTrace();
			}
		} else {
			response.getWriter().write("error:ID不能为空");
		}
	}

	/**
	 * 获取单个考勤记录（用于编辑）
	 */
	private void getAttendance(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");

		if (idStr != null && !idStr.trim().isEmpty()) {
			try {
				Integer id = Integer.parseInt(idStr);
				Attendance attendance = attendanceDao.findById(id);

				if (attendance != null) {
					response.setContentType("application/json;charset=UTF-8");
					SimpleDateFormat timeSdf = new SimpleDateFormat("HH:mm");
					SimpleDateFormat dateSdf = new SimpleDateFormat(
							"yyyy-MM-dd");

					// 格式化签到时间
					String checkInTime = "";
					if (attendance.getCheckInTime() != null) {
						checkInTime = timeSdf.format(attendance
								.getCheckInTime());
					}
					// 格式化签退时间
					String checkOutTime = "";
					if (attendance.getCheckOutTime() != null) {
						checkOutTime = timeSdf.format(attendance
								.getCheckOutTime());
					}

					// 格式化日期
					String date = dateSdf.format(attendance.getDate());

					// 构建JSON响应
					String json = "{\"id\":" + attendance.getId()
							+ ",\"userId\":" + attendance.getUserId()
							+ ",\"checkInTime\":\"" + checkInTime + "\""
							+ ",\"checkOutTime\":\"" + checkOutTime + "\""
							+ ",\"date\":\"" + date + "\"" + ",\"status\":\""
							+ attendance.getStatus() + "\"}";
					response.getWriter().write(json);
				} else {
					response.getWriter().write("error:考勤记录不存在");
				}
			} catch (NumberFormatException e) {
				response.getWriter().write("error:ID格式错误");
				e.printStackTrace();
			} catch (Exception e) {
				response.getWriter().write("error:获取考勤记录失败");
				e.printStackTrace();
			}
		} else {
			response.getWriter().write("error:ID不能为空");
		}
	}
}