package com.studio.servlet;

import com.studio.dao.TaskDao;
import com.studio.dao.UserDao;
import com.studio.entity.Task;
import com.studio.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/task")
public class TaskServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private TaskDao taskDao = new TaskDao();
    private UserDao userDao = new UserDao();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        String action = request.getParameter("action");
        
        if (action == null || action.equals("list")) {
            listTasks(request, response);
        } else if (action.equals("delete")) {
            deleteTask(request, response);
        } else if (action.equals("get")) {
            getTask(request, response);
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        String action = request.getParameter("action");
        
        if (action != null && action.equals("add")) {
            addTask(request, response);
        } else if (action != null && action.equals("update")) {
            updateTask(request, response);
        }
    }
private void listTasks(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Task> taskList = taskDao.findAll();
        List<User> userList = userDao.findAll();
        request.setAttribute("taskList", taskList);
        request.setAttribute("userList", userList);
        request.getRequestDispatcher("/task.jsp").forward(request, response);
    }
    
    private void addTask(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String taskTime = request.getParameter("taskTime");
        String userIdStr = request.getParameter("userId");
        String progress = request.getParameter("progress");
        String startTimeStr = request.getParameter("startTime");
        String endTimeStr = request.getParameter("endTime");
        String status = request.getParameter("status");
        
        if (taskTime == null || taskTime.trim().isEmpty() || 
            userIdStr == null || userIdStr.trim().isEmpty() ||
            progress == null || progress.trim().isEmpty() ||
            startTimeStr == null || startTimeStr.trim().isEmpty() ||
            endTimeStr == null || endTimeStr.trim().isEmpty() ||
            status == null || status.trim().isEmpty()) {
            response.getWriter().write("error:所有字段不能为空");
            return;
        }
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            Date startDate = sdf.parse(startTimeStr);
            Date endDate = sdf.parse(endTimeStr);
            
            Task task = new Task();
            task.setTaskTime(taskTime.trim());
            task.setUserId(Integer.parseInt(userIdStr));
            task.setProgress(progress.trim());
            task.setStartTime(new Timestamp(startDate.getTime()));
            task.setEndTime(new Timestamp(endDate.getTime()));
            task.setStatus(status.trim());
            
            boolean result = taskDao.add(task);
if (result) {
                response.getWriter().write("success");
            } else {
                response.getWriter().write("error:添加失败");
            }
        } catch (ParseException e) {
            response.getWriter().write("error:日期格式错误");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            response.getWriter().write("error:用户ID格式错误");
            e.printStackTrace();
        } catch (Exception e) {
            response.getWriter().write("error:添加失败");
            e.printStackTrace();
        }
    }
    
    private void updateTask(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String taskTime = request.getParameter("taskTime");
        String userIdStr = request.getParameter("userId");
        String progress = request.getParameter("progress");
        String startTimeStr = request.getParameter("startTime");
        String endTimeStr = request.getParameter("endTime");
        String status = request.getParameter("status");
        
        if (idStr == null || idStr.trim().isEmpty() ||
            taskTime == null || taskTime.trim().isEmpty() || 
            userIdStr == null || userIdStr.trim().isEmpty() ||
            progress == null || progress.trim().isEmpty() ||
            startTimeStr == null || startTimeStr.trim().isEmpty() ||
            endTimeStr == null || endTimeStr.trim().isEmpty() ||
            status == null || status.trim().isEmpty()) {
            response.getWriter().write("error:所有字段不能为空");
            return;
        }
try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            Date startDate = sdf.parse(startTimeStr);
            Date endDate = sdf.parse(endTimeStr);
            
            Task task = new Task();
            task.setId(Integer.parseInt(idStr.trim()));
            task.setTaskTime(taskTime.trim());
            task.setUserId(Integer.parseInt(userIdStr.trim()));
            task.setProgress(progress.trim());
            task.setStartTime(new Timestamp(startDate.getTime()));
            task.setEndTime(new Timestamp(endDate.getTime()));
            task.setStatus(status.trim());
            
            boolean result = taskDao.update(task);
            
            if (result) {
                response.getWriter().write("success");
            } else {
                response.getWriter().write("error:更新失败");
            }
        } catch (ParseException e) {
            response.getWriter().write("error:日期格式错误");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            response.getWriter().write("error:ID或用户ID格式错误");
            e.printStackTrace();
        } catch (Exception e) {
            response.getWriter().write("error:更新失败");
            e.printStackTrace();
        }
    }
    
    private void deleteTask(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        
        if (idStr != null && !idStr.trim().isEmpty()) {
            try {
                Integer id = Integer.parseInt(idStr.trim());
                boolean result = taskDao.delete(id);
                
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
private void getTask(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        
        if (idStr != null && !idStr.trim().isEmpty()) {
            try {
                Integer id = Integer.parseInt(idStr.trim());
                Task task = taskDao.findById(id);
                
                if (task != null) {
                    response.setContentType("application/json;charset=UTF-8");
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
                    String startTime = sdf.format(task.getStartTime());
                    String endTime = sdf.format(task.getEndTime());
                    
                    String json = "{\"id\":" + task.getId() + 
                                ",\"taskTime\":\"" + escapeJson(task.getTaskTime()) + "\"" +
                                ",\"userId\":" + task.getUserId() +
                                ",\"progress\":\"" + escapeJson(task.getProgress()) + "\"" +
                                ",\"startTime\":\"" + startTime + "\"" +
                                ",\"endTime\":\"" + endTime + "\"" +
                                ",\"status\":\"" + escapeJson(task.getStatus()) + "\"}";
                    response.getWriter().write(json);
                } else {
                    response.getWriter().write("error:任务不存在");
                }
            } catch (NumberFormatException e) {
                response.getWriter().write("error:ID格式错误");
                e.printStackTrace();
            } catch (Exception e) {
                response.getWriter().write("error:获取任务失败");
                e.printStackTrace();
            }
        } else {
            response.getWriter().write("error:ID不能为空");
        }
    }
    
    /**
     * 转义JSON字符串中的特殊字符
     */
    private String escapeJson(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}