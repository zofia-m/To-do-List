import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    public final List<Task> list = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title) {
        Task task = new Task(nextId++, title);
        list.add(task);
        return task;
    }

    public void listTasks() {
        if (list.isEmpty()) {
            System.out.println("Brak zadań na liście!");
            return;
        }
        for (Task task : list) {
            System.out.println(task);
        }
    }

    public boolean markCompleted(int id) {
        for (Task task : list) {
            if (task.getId() == id) {
                task.setCompleted(true);
                return true;
            };
        }
        return false;
    }

    public boolean deleteTask(int id) {
        return list.removeIf(task -> task.getId() == id);
    }
}
