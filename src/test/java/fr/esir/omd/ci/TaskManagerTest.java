package fr.esir.omd.ci;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;
import org.junit.Test;

/**
 * Tests unitaires pour la classe {@link TaskManager}.
 */
public class TaskManagerTest {

  @Test
  public void testInitialTaskListIsEmpty() {
    TaskManager manager = new TaskManager();
    assertTrue(manager.getTasks().isEmpty());
  }

  @Test
  public void testAddTask() {
    TaskManager manager = new TaskManager();
    Task task = new Task("Réviser OMD", "Configurer JaCoCo et PMD", false);

    manager.addTask(task);

    List<Task> tasks = manager.getTasks();
    assertEquals(1, tasks.size());
    assertEquals("Réviser OMD", tasks.get(0).getTitle());
    assertEquals("Configurer JaCoCo et PMD", tasks.get(0).getDescription());
  }

  @Test
  public void testAddMultipleTasks() {
    TaskManager manager = new TaskManager();
    manager.addTask(new Task("Tâche 1", "Description 1", false));
    manager.addTask(new Task("Tâche 2", "Description 2", true));

    assertEquals(2, manager.getTasks().size());
  }
}
