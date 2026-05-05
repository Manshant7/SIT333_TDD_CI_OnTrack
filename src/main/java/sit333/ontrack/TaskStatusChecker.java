package sit333.ontrack;

public class TaskStatusChecker {

    public String checkStatus(boolean submitted, boolean reviewed, boolean passed) {

        if (!submitted) {
            return "Not Submitted";
        }

        if (submitted && !reviewed) {
            return "Submitted";
        }

        if (submitted && reviewed && !passed) {
            return "Needs Resubmission";
        }

        if (submitted && reviewed && passed) {
            return "Completed";
        }

        return "Invalid Status";
    }
}
