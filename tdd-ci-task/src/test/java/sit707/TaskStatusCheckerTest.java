package sit707;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TaskStatusCheckerTest {

    @Test
    public void testValidTaskIdReturnsSubmitted() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.getTaskStatus("T1");
        assertEquals("Submitted", result);
    }

    @Test
    public void testReviewedTaskIdReturnsReviewed() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.getTaskStatus("T2");
        assertEquals("Reviewed", result);
    }

    @Test
    public void testCompletedTaskIdReturnsCompleted() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.getTaskStatus("T3");
        assertEquals("Completed", result);
    }

    @Test
    public void testInvalidTaskIdReturnsErrorMessage() {
        TaskStatusChecker checker = new TaskStatusChecker();
        String result = checker.getTaskStatus("ABC");
        assertEquals("Invalid Task ID", result);
    }
}