package sit707.rightbicep;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OnTrackFunctionsTest {

    OnTrackFunctions functions = new OnTrackFunctions();

    // Right - correct result
    @Test
    public void testTaskStatusValid() {
        assertEquals("Submitted", functions.checkTaskStatus("T1"));
    }

    // B - boundary condition
    @Test
    public void testTaskStatusEmpty() {
        assertEquals("Invalid Task ID", functions.checkTaskStatus(""));
    }

    // I - inverse relationship
    @Test
    public void testCalculateMarks() {
        assertEquals(80, functions.calculateMarks(40, 40));
    }

    // C - cross-check result
    @Test
    public void testNegativeMarks() {
        assertEquals(-1, functions.calculateMarks(-10, 20));
    }

    // E - error condition
    @Test
    public void testLoginNullInput() {
        assertFalse(functions.loginStudent(null, null));
    }

    // P - performance/basic valid check
    @Test
    public void testValidLogin() {
        assertTrue(functions.loginStudent("student", "deakin123"));
    }
    
 // Additional boundary test
    @Test
    public void testZeroMarks() {
        assertEquals(0, functions.calculateMarks(0, 0));
    }

    // Additional invalid login test
    @Test
    public void testInvalidLogin() {
        assertFalse(functions.loginStudent("wrong", "user"));
    }

    // Additional invalid task ID test
    @Test
    public void testInvalidTaskStatus() {
        assertEquals("Invalid Task ID",
                functions.checkTaskStatus("XYZ"));
    }
}