package com.studio.entity;

import java.io.Serializable;
import java.sql.Timestamp;

public class Task implements Serializable {
	private static final long serialVersionUID = 1L;

	private Integer id;
	private String taskTime;
	private Integer userId;
	private String progress;
	private Timestamp startTime;
	private Timestamp endTime;
	private String status;

	// 关联用户名称（用于显示）
	private String userName;

	public Task() {
	}

	public Task(Integer id, String taskTime, Integer userId, String progress,
			Timestamp startTime, Timestamp endTime, String status) {
		this.id = id;
		this.taskTime = taskTime;
		this.userId = userId;
		this.progress = progress;
		this.startTime = startTime;
		this.endTime = endTime;
		this.status = status;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTaskTime() {
		return taskTime;
	}

	public void setTaskTime(String taskTime) {
		this.taskTime = taskTime;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getProgress() {
		return progress;
	}

	public void setProgress(String progress) {
		this.progress = progress;
	}

	public Timestamp getStartTime() {
		return startTime;
	}

	public void setStartTime(Timestamp startTime) {
		this.startTime = startTime;
	}

	public Timestamp getEndTime() {
		return endTime;
	}

	public void setEndTime(Timestamp endTime) {
		this.endTime = endTime;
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
		return "Task{" + "id=" + id + ", taskTime='" + taskTime + '\''
				+ ", userId=" + userId + ", progress='" + progress + '\''
				+ ", status='" + status + '\'' + '}';
	}
}