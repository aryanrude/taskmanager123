<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Create Task</title>
</head>
<body>
    <h1>Create New Task</h1>
    <form action="<c:url value="/tasks/create"/>" method="post">
        <label for="title">Title:</label><br>
        <input type="text" id="title" name="title" required><br>
        <label for="dueDate">Due Date:</label><br>
        <input type="date" id="dueDate" name="dueDate" required><br>
        <label for="status">Status:</label><br>
        <select id="status" name="status">
            <option value="PENDING">Pending</option>
            <option value="DONE">Done</option>
        </select><br><br>
        <input type="submit" value="Save Task">
    </form>
    <a href="<c:url value="/tasks/list"/>">Back to List</a>
</body>
</html>