<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Task Manager MVC</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .group-header {
            cursor: pointer;
            background-color: #007BFF;
            color: white;
            padding: 10px;
            margin-top: 15px;
            border-radius: 5px;
        }
        .group-content {
            padding: 10px;
            border: 1px solid #ccc;
            border-top: none;
            border-radius: 0 0 5px 5px;
        }
    </style>
    <script>
        function toggleGroup(id) {
            var content = document.getElementById(id);
            if (content.style.display === "none") {
                content.style.display = "block";
            } else {
                content.style.display = "none";
            }
        }
    </script>
</head>
<body>
<h1>Task Manager (Вариант 9)</h1>

<h2>1. Группировка по статусу</h2>

<div class="group-header" onclick="toggleGroup('activeGroup')">Активные задачи (Нажми для сворачивания) 🔽</div>
<div id="activeGroup" class="group-content">
    <ul>
        <c:forEach var="task" items="${activeTasks}">
            <li>ID: ${task.id} | <b>${task.title}</b> | Создано: ${task.createdDate}</li>
        </c:forEach>
    </ul>
</div>

<div class="group-header" onclick="toggleGroup('completedGroup')">Выполненные задачи 🔽</div>
<div id="completedGroup" class="group-content">
    <ul>
        <c:forEach var="task" items="${completedTasks}">
            <li>ID: ${task.id} | <del>${task.title}</del> | Создано: ${task.createdDate}</li>
        </c:forEach>
    </ul>
</div>

<h2>2. Группировка по дате</h2>

<c:forEach var="entry" items="${tasksByDate}">
    <div class="group-header" onclick="toggleGroup('date_${entry.key}')">Задачи на дату: ${entry.key} 🔽</div>
    <div id="date_${entry.key}" class="group-content">
        <ul>
            <c:forEach var="task" items="${entry.value}">
                <li>${task.title} (Статус: ${task.completed ? 'Готово' : 'В процессе'})</li>
            </c:forEach>
        </ul>
    </div>
</c:forEach>

</body>
</html>