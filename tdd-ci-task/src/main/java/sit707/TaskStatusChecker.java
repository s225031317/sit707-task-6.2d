package sit707;

public class TaskStatusChecker {
    
    public String getTaskStatus(String taskId) {
        if (taskId == null || taskId.isEmpty()) {
            return "Invalid Task ID";
        }

        if (taskId.equals("T1")) {
            return "Submitted";
        } else if (taskId.equals("T2")) {
            return "Reviewed";
        } else if (taskId.equals("T3")) {
            return "Completed";
        } else {
            return "Invalid Task ID";
        }
    }
}