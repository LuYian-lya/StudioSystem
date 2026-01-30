package com.studio.entity;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;

public class Attendance implements Serializable {
	private static final long serialVersionUID = 1L;

	private Integer id;
	private Integer userId;
	private Time checkInTime;
	private Time checkOutTime;
	private Date date;
	private String status;

	// 关联用户名称（用于显示）
	private String userName;

	public Attendance() {
	}

	public Attendance(Integer id, Integer userId, Time checkInTime,
			Time checkOutTime, Date date, String status) {
		this.id = id;
		this.userId = userId;
		this.checkInTime = checkInTime;
		this.checkOutTime = checkOutTime;
		this.date = date;
		this.status = status;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Time getCheckInTime() {
		return checkInTime;
	}

	public void setCheckInTime(Time checkInTime) {
		this.checkInTime = checkInTime;
	}

	public Time getCheckOutTime() {
		return checkOutTime;
	}

	public void setCheckOutTime(Time checkOutTime) {
		this.checkOutTime = checkOutTime;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	@Override
	public String toString() {
		return "Attendance{" + "id=" + id + ", userId=" + userId + ", date="
				+ date + ", status='" + status + '\'' + '}';
	}
}