package com.studio.servlet;

import com.studio.dao.UserDao;
import com.studio.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/user")
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDao userDao = new UserDao();

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		String action = request.getParameter("action");

		if (action == null || action.equals("list")) {
			listUsers(request, response);
		} else if (action.equals("delete")) {
			deleteUser(request, response);
		} else if (action.equals("get")) {
			getUser(request, response);
		}
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		String action = request.getParameter("action");

		if (action.equals("add")) {
			addUser(request, response);
		} else if (action.equals("update")) {
			updateUser(request, response);
		}
	}

	private void listUsers(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		List<User> userList = userDao.findAll();
		request.setAttribute("userList", userList);
		request.getRequestDispatcher("/user.jsp").forward(request, response);
	}

	private void addUser(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String name = request.getParameter("name");
		String role = request.getParameter("role");

		if (username == null || username.trim().isEmpty() || password == null
				|| password.trim().isEmpty() || name == null
				|| name.trim().isEmpty() || role == null
				|| role.trim().isEmpty()) {
			response.getWriter().write("error:所有字段不能为空");
			return;
		}

		if (userDao.checkUsername(username.trim())) {
			response.getWriter().write("error:用户名已存在");
			return;
		}

		User user = new User();
		user.setUsername(username.trim());
		user.setPassword(password);
		user.setName(name.trim());
		user.setRole(role.trim());

		boolean result = userDao.add(user);

		if (result) {
			response.getWriter().write("success");
		} else {
			response.getWriter().write("error:添加失败");
		}
	}

	private void updateUser(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String name = request.getParameter("name");
		String role = request.getParameter("role");

		if (idStr == null || username == null || username.trim().isEmpty()
				|| password == null || password.trim().isEmpty()
				|| name == null || name.trim().isEmpty() || role == null
				|| role.trim().isEmpty()) {
			response.getWriter().write("error:所有字段不能为空");
			return;
		}

		User user = new User();
		user.setId(Integer.parseInt(idStr));
		user.setUsername(username.trim());
		user.setPassword(password);
		user.setName(name.trim());
		user.setRole(role.trim());

		boolean result = userDao.update(user);

		if (result) {
			response.getWriter().write("success");
		} else {
			response.getWriter().write("error:更新失败");
		}
	}

	private void deleteUser(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");

		if (idStr != null && !idStr.trim().isEmpty()) {
			Integer id = Integer.parseInt(idStr);
			boolean result = userDao.delete(id);

			if (result) {
				response.getWriter().write("success");
			} else {
				response.getWriter().write("error:删除失败");
			}
		} else {
			response.getWriter().write("error:ID不能为空");
		}
	}

	private void getUser(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");

		if (idStr != null && !idStr.trim().isEmpty()) {
			Integer id = Integer.parseInt(idStr);
			User user = userDao.findById(id);

			if (user != null) {
				response.setContentType("application/json;charset=UTF-8");
				String json = "{\"id\":" + user.getId() + ",\"username\":\""
						+ user.getUsername() + "\"" + ",\"password\":\""
						+ user.getPassword() + "\"" + ",\"name\":\""
						+ user.getName() + "\"" + ",\"role\":\""
						+ user.getRole() + "\"}";
				response.getWriter().write(json);
			} else {
				response.getWriter().write("error:用户不存在");
			}
		}
	}
}