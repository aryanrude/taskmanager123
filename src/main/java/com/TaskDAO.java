package com;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    public void createTask(Task task) throws SQLException {
        String sql = "INSERT INTO tasks (user_id, title, due_date, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, task.getUserId());
            ps.setString(2, task.getTitle());
            ps.setDate(3, task.getDueDate());
            ps.setString(4, task.getStatus());
            ps.executeUpdate();
        }
    }

    public List<Task> getTasksByUserId(int userId, int offset, int limit) throws SQLException {
        String sql = "SELECT * FROM tasks WHERE user_id = ? LIMIT ?, ?";
        List<Task> tasks = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, offset);
            ps.setInt(3, limit);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tasks.add(extractTask(rs));
            }
        }
        return tasks;
    }
    
    // Additional methods for updating/searching tasks can be added here following the same pattern.
    private Task extractTask(ResultSet rs) throws SQLException {
        Task task = new Task();
        task.setId(rs.getInt("id"));
        task.setUserId(rs.getInt("user_id"));
        task.setTitle(rs.getString("title"));
        task.setDueDate(rs.getDate("due_date"));
        task.setStatus(rs.getString("status"));
        return task;
    }
}
