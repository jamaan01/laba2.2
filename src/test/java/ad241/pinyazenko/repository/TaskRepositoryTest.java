package ad241.pinyazenko.repository;

import ad241.pinyazenko.model.Task;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class TaskRepositoryTest {

    @Test
    public void testGroupByStatus() {
        List<Task> activeTasks = TaskRepository.getTasksByStatus(false);
        List<Task> completedTasks = TaskRepository.getTasksByStatus(true);

        for (Task task : activeTasks) {
            assertFalse(task.isCompleted());
        }
        for (Task task : completedTasks) {
            assertTrue(task.isCompleted());
        }
    }

    @Test
    public void testGroupByDate() {
        Map<LocalDate, List<Task>> grouped = TaskRepository.getTasksGroupedByDate();
        assertTrue(grouped.containsKey(LocalDate.of(2026, 4, 1)));
        assertTrue(grouped.containsKey(LocalDate.of(2026, 4, 3)));
    }

    @Test
    public void testGroupingStructure() {
        Map<LocalDate, List<Task>> grouped = TaskRepository.getTasksGroupedByDate();
        List<Task> april3Tasks = grouped.get(LocalDate.of(2026, 4, 3));

        assertNotNull(april3Tasks);
        assertEquals(2, april3Tasks.size());
    }
}