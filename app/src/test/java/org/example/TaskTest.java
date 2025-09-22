package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {
    @Test
    public void testTaskIsIncomplete() {
        Task t = new Task("Do homework");
        assertFalse(t.isCompleted());
        assertEquals("[ ]  Do homework", t.toString());
    }
    @Test
    public void testMarkTaskAsCompleted() {
        Task t = new Task("Wash dishes");
        t.markAsCompleted();
        assertTrue(t.isCompleted());
        assertEquals("[X]  Wash dishes", t.toString());
    }
    @Test
    public void testMarkIncomplete() {
        Task t = new Task("Pay bills");
        t.markAsCompleted();
        t.markIncomplete();
        assertFalse(t.isCompleted());
        assertEquals("[ ]  Pay bills", t.toString());
    }
}