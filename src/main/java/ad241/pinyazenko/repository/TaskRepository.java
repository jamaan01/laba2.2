package ad241.pinyazenko.repository;

import ad241.pinyazenko.model.Task;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskRepository {
    private static List<Task> tasks = new ArrayList<>();

    static {
        tasks.add(new Task(1, "Study MVC", true, LocalDate.of(2026, 4, 1)));
        tasks.add(new Task(2, "Write JSP", false, LocalDate.of(2026, 4, 3)));
        tasks.add(new Task(3, "Finish Lab", false, LocalDate.of(2026, 4, 3)));
    }

    public static List<Task> getTasksByStatus(boolean isCompleted) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.isCompleted() == isCompleted) {
                result.add(task);
            }
        }
        return result;
    }

    public static Map<LocalDate, List<Task>> getTasksGroupedByDate() {
        Map<LocalDate, List<Task>> grouped = new HashMap<>();
        for (Task task : tasks) {
            LocalDate date = task.getCreatedDate();
            if (!grouped.containsKey(date)) {
                grouped.put(date, new ArrayList<>());
            }
            grouped.get(date).add(task);
        }
        return grouped;
    }
}