package ad241.pinyazenko.controller;

import ad241.pinyazenko.repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/tasks")
public class TaskController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.setAttribute("activeTasks", TaskRepository.getTasksByStatus(false));
        req.setAttribute("completedTasks", TaskRepository.getTasksByStatus(true));
        req.setAttribute("tasksByDate", TaskRepository.getTasksGroupedByDate());

        req.getRequestDispatcher("/WEB-INF/views/tasks.jsp").forward(req, resp);
    }
}