package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskListTest {
    @Test
    public void testCreateNewTask() {
        TaskList list = new TaskList();
        list.createNewTask("Read book");
        assertEquals(1, list.getTasks().size());
        assertEquals("Read book", list.getTasks().get(0).getDescription());
        assertFalse(list.getTasks().get(0).isCompleted());
    }
    @Test
    public void testCreateCompletedTask() {
        TaskList list = new TaskList();
        list.createNewTaskCompleted("Finish homework", true);
        assertEquals(1, list.getTasks().size());
        assertTrue (list.getTasks().get(0).isCompleted());
    }
    @Test
    public void testMarkTaskCompleted() {
        TaskList list = new TaskList();
        list.createNewTaskCompleted("Wash car", true);
        list.markTaskCompleted(1);
        assertTrue(list.getTasks().get(0).isCompleted());
    }
    @Test
    public void testMarkTaskIncomplete() {
        TaskList list = new TaskList();
        list.createNewTaskCompleted("Clean room", true);
        list.markTaskIncomplete(1);
        assertFalse(list.getTasks().get(0).isCompleted());
    }
    @Test
    public void testInvalidTaskNumber() {
        TaskList list = new TaskList();
        list.createNewTask("Do laundry");
        list.markTaskCompleted(99);
        list.markTaskIncomplete(0);
        //CrashTester
    }
}
