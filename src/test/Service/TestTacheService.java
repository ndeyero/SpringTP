package sn.isep.dbe.GestionTache;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Arrays;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    private final TaskRepository taskRepository = Mockito.mock(TaskRepository.class);
    private final TaskService taskService = new TaskService(taskRepository);

    @Test
    void testCreateTask() {
        Task task = new Task();
        task.setTitle("Test");

        when(taskRepository.save(task)).thenReturn(task);

        Task saved = taskService.createTask(task);
        assertEquals("Test", saved.getTitle());
    }

    @Test
    void testGetTaskById() {
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Lecture");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task found = taskService.getTaskById(1L);
        assertEquals("Lecture", found.getTitle());
    }

    @Test
    void testGetAllTasks() {
        Task t1 = new Task();
        t1.setTitle("T1");
        Task t2 = new Task();
        t2.setTitle("T2");

        when(taskRepository.findAll()).thenReturn(Arrays.asList(t1, t2));

        assertEquals(2, taskService.getAllTasks().size());
    }
}
