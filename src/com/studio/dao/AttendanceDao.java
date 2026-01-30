package com.studio.dao;

import com.studio.entity.Attendance;
import com.studio.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDao {

	/**
	 * 查询所有考勤记录（包含用户名称）
	 */
	public List<Attendance> findAll() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Attendance> attendanceList = new ArrayList<Attendance>();

		try {
			conn = DBUtil.getConnection();
			String sql = "SELECT a.*, u.name as user_name FROM attendance a "
					+ "LEFT JOIN users u ON a.user_id = u.id ORDER BY a.date DESC, a.id DESC";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Attendance attendance = new Attendance();
				attendance.setId(rs.getInt("id"));
				attendance.setUserId(rs.getInt("user_id"));
				attendance.setCheckInTime(rs.getTime("check_in_time"));
				attendance.setCheckOutTime(rs.getTime("check_out_time"));
				attendance.setDate(rs.getDate("date"));
				attendance.setStatus(rs.getString("status"));
				attendance.setUserName(rs.getString("user_name"));
				attendanceList.add(attendance);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt, rs);
		}

		return attendanceList;
	}

	/**
	 * 根据ID查询考勤记录
	 */
	public Attendance findById(Integer id) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Attendance attendance = null;

		try {
			conn = DBUtil.getConnection();
			String sql = "SELECT a.*, u.name as user_name FROM attendance a "
					+ "LEFT JOIN users u ON a.user_id = u.id WHERE a.id = ?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, id);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				attendance = new Attendance();
				attendance.setId(rs.getInt("id"));
				attendance.setUserId(rs.getInt("user_id"));
				attendance.setCheckInTime(rs.getTime("check_in_time"));
				attendance.setCheckOutTime(rs.getTime("check_out_time"));
				attendance.setDate(rs.getDate("date"));
				attendance.setStatus(rs.getString("status"));
				attendance.setUserName(rs.getString("user_name"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt, rs);
		}

		return attendance;
	}

	/**
	 * 添加考勤记录
	 */
	public boolean add(Attendance attendance) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean flag = false;

		try {
			conn = DBUtil.getConnection();
			String sql = "INSERT INTO attendance(user_id, check_in_time, check_out_time, date, status) "
					+ "VALUES(?, ?, ?, ?, ?)";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, attendance.getUserId());
			pstmt.setTime(2, attendance.getCheckInTime());
			pstmt.setTime(3, attendance.getCheckOutTime());
			pstmt.setDate(4, attendance.getDate());
			pstmt.setString(5, attendance.getStatus());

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
	 * 更新考勤记录
	 */
	public boolean update(Attendance attendance) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean flag = false;

		try {
			conn = DBUtil.getConnection();
			String sql = "UPDATE attendance SET user_id=?, check_in_time=?, check_out_time=?, "
					+ "date=?, status=? WHERE id=?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, attendance.getUserId());
			pstmt.setTime(2, attendance.getCheckInTime());
			pstmt.setTime(3, attendance.getCheckOutTime());
			pstmt.setDate(4, attendance.getDate());
			pstmt.setString(5, attendance.getStatus());
			pstmt.setInt(6, attendance.getId());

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
	 * 删除考勤记录
	 */
	public boolean delete(Integer id) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean flag = false;

		try {
			conn = DBUtil.getConnection();
			String sql = "DELETE FROM attendance WHERE id=?";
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
	 * 根据用户ID查询考勤记录
	 */
	public List<Attendance> findByUserId(Integer userId) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<Attendance> attendanceList = new ArrayList<Attendance>();

		try {
			conn = DBUtil.getConnection();
			String sql = "SELECT a.*, u.name as user_name FROM attendance a "
					+ "LEFT JOIN users u ON a.user_id = u.id WHERE a.user_id = ? "
					+ "ORDER BY a.date DESC, a.id DESC";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, userId);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Attendance attendance = new Attendance();
				attendance.setId(rs.getInt("id"));
				attendance.setUserId(rs.getInt("user_id"));
				attendance.setCheckInTime(rs.getTime("check_in_time"));
				attendance.setCheckOutTime(rs.getTime("check_out_time"));
				attendance.setDate(rs.getDate("date"));
				attendance.setStatus(rs.getString("status"));
				attendance.setUserName(rs.getString("user_name"));
				attendanceList.add(attendance);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn, pstmt, rs);
		}

		return attendanceList;
	}
}