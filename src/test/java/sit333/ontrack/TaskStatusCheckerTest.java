package sit333.ontrack;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class TaskStatusCheckerTest {

    @Test
    public void testNotSubmittedStatus() {
        TaskStatusChecker checker = new TaskStatusChecker();
        assertEquals("Not Submitted", checker.checkStatus(false, false, false));
    }

    @Test
    public void testSubmittedStatus() {
        TaskStatusChecker checker = new TaskStatusChecker();
        assertEquals("Submitted", checker.checkStatus(true, false, false));
    }

    @Test
    public void testNeedsResubmissionStatus() {
        TaskStatusChecker checker = new TaskStatusChecker();
        assertEquals("Needs Resubmission", checker.checkStatus(true, true, false));
    }

    @Test
    public void testCompletedStatus() {
        TaskStatusChecker checker = new TaskStatusChecker();
        assertEquals("Completed", checker.checkStatus(true, true, true));
    }
}
