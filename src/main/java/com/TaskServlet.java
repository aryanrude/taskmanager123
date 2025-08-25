package com;



import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/tasks/*")
public class TaskServlet extends HttpServlet {
    private TaskDAO taskDAO = new TaskDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getPathInfo();
        if (action == null || action.equals("/list")) {
            listTasks(req, resp);
        } else if (action.equals("/new")) {
            req.getRequestDispatcher("/task-form.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getPathInfo();
        if (action != null && action.equals("/create")) {
            createTask(req, resp);
        }
    }

    private void listTasks(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        int userId = user.getId();
        List<Task> tasks;

        // Check cache first
        tasks = TaskCacheManager.getTasks(userId);
        if (tasks != null) {
            req.setAttribute("tasks", tasks);
            req.getRequestDispatcher("/tasks.jsp").forward(req, resp);
            return;
        }

        // If not in cache, fetch from DB
        try {
            int page = req.getParameter("page") != null ? Integer.parseInt(req.getParameter("page")) : 1;
            int limit = 5;
            int offset = (page - 1) * limit;

            tasks = taskDAO.getTasksByUserId(userId, offset, limit);
            TaskCacheManager.putTasks(userId, tasks); // Cache the fetched tasks

            req.setAttribute("tasks", tasks);
            req.getRequestDispatcher("/tasks.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Database error.", e);
        }
    }

    private void createTask(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        Task task = new Task();
        task.setUserId(user.getId());
        task.setTitle(req.getParameter("title"));
        task.setDueDate(Date.valueOf(req.getParameter("dueDate")));
        task.setStatus(req.getParameter("status"));

        try {
            taskDAO.createTask(task);
            TaskCacheManager.invalidateCache(user.getId()); // Invalidate cache on update
            resp.sendRedirect("list");
        } catch (SQLException e) {
            throw new ServletException("Database error.", e);
        }
    }
}