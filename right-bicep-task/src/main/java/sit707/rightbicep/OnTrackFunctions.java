package sit707.rightbicep;

public class OnTrackFunctions {

    public String checkTaskStatus(String taskId) {

        if (taskId == null || taskId.isEmpty()) {
            return "Invalid Task ID";
        }

        if (taskId.equals("T1")) {
            return "Submitted";
        } else if (taskId.equals("T2")) {
            return "Reviewed";
        } else if (taskId.equals("T3")) {
            return "Completed";
        }

        return "Invalid Task ID";
    }

    public int calculateMarks(int task1, int task2) {

        if (task1 < 0 || task2 < 0) {
            return -1;
        }

        return task1 + task2;
    }

    public boolean loginStudent(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        return username.equals("student") && password.equals("deakin123");
    }
}