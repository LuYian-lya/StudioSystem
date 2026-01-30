package com.studio.dao;

import com.studio.entity.Task;
import com.studio.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TaskDao {

	/**
	 * 查询所有任务（包含用户名称）
	 */
	public List<Task> findAll() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Task> taskList = new ArrayList<Task>();

		try {
			conn = DBUtil.getConnection();
			String sql = "SELECT t.*, u.name as user_name FROM task t "
					+ "LEFT JOIN users u ON t.user_id = u.id ORDER BY t.id DESC";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Task task = new Task();
				task.setId(rs.getInt("id"));
				task.setTaskTime(rs.getString("task_time"));
				task.setUserId(rs.getInt("user_id"));
				task.setProgress(rs.getString("progress"));
				task.setStartTime(rs.getTimestamp("start_time"));
				task.setEndTime(rs.getTimestamp("end_time"));
				task.setStatus(rs.getString("status"));
				task.setUserName(rs.getString("user_name"));
				taskList.add(task);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt, rs);
		}

		return taskList;
	}

	/**
	 * 根据ID查询任务
	 */
	public Task findById(Integer id) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Task task = null;

		try {
			conn = DBUtil.getConnection();
			String sql = "SELECT t.*, u.name as user_name FROM task t "
					+ "LEFT JOIN users u ON t.user_id = u.id WHERE t.id = ?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, id);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				task = new Task();
				task.setId(rs.getInt("id"));
				task.setTaskTime(rs.getString("task_time"));
				task.setUserId(rs.getInt("user_id"));
				task.setProgress(rs.getString("progress"));
				task.setStartTime(rs.getTimestamp("start_time"));
				task.setEndTime(rs.getTimestamp("end_time"));
				task.setStatus(rs.getString("status"));
				task.setUserName(rs.getString("user_name"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt, rs);
		}

		return task;
	}

	/**
	 * 添加任务
	 */
	public boolean add(Task task) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean flag = false;

		try {
			conn = DBUtil.getConnection();
			String sql = "INSERT INTO task(task_time, user_id, progress, start_time, end_time, status) "
					+ "VALUES(?, ?, ?, ?, ?, ?)";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, task.getTaskTime());
			pstmt.setInt(2, task.getUserId());
			pstmt.setString(3, task.getProgress());
			pstmt.setTimestamp(4, task.getStartTime());
			pstmt.setTimestamp(5, task.getEndTime());
			pstmt.setString(6, task.getStatus());

			int count = pstmt.executeUpdate();
			if (count > 0) {
				flag = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt);
		}

		return flag;
	}

	/**
	 * 更新任务
	 */
	public boolean update(Task task) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean flag = false;

		try {
			conn = DBUtil.getConnection();
			String sql = "UPDATE task SET task_time=?, user_id=?, progress=?, "
					+ "start_time=?, end_time=?, status=? WHERE id=?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, task.getTaskTime());
			pstmt.setInt(2, task.getUserId());
			pstmt.setString(3, task.getProgress());
			pstmt.setTimestamp(4, task.getStartTime());
			pstmt.setTimestamp(5, task.getEndTime());
			pstmt.setString(6, task.getStatus());
			pstmt.setInt(7, task.getId());

			int count = pstmt.executeUpdate();
			if (count > 0) {
				flag = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt);
		}

		return flag;
	}

	/**
	 * 删除任务
	 */
	public boolean delete(Integer id) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean flag = false;

		try {
			conn = DBUtil.getConnection();
			String sql = "DELETE FROM task WHERE id=?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, id);

			int count = pstmt.executeUpdate();
			if (count > 0) {
				flag = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt);
		}

		return flag;
	}

	/**
	 * 根据用户ID查询任务
	 */
	public List<Task> findByUserId(Integer userId) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Task> taskList = new ArrayList<Task>();

		try {
			conn = DBUtil.getConnection();
			String sql = "SELECT t.*, u.name as user_name FROM task t "
					+ "LEFT JOIN users u ON t.user_id = u.id WHERE t.user_id = ? ORDER BY t.id DESC";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, userId);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Task task = new Task();
				task.setId(rs.getInt("id"));
				task.setTaskTime(rs.getString("task_time"));
				task.setUserId(rs.getInt("user_id"));
				task.setProgress(rs.getString("progress"));
				task.setStartTime(rs.getTimestamp("start_time"));
				task.setEndTime(rs.getTimestamp("end_time"));
				task.setStatus(rs.getString("status"));
				task.setUserName(rs.getString("user_name"));
				taskList.add(task);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt, rs);
		}

		return taskList;
	}
}