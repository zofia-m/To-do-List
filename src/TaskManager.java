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

    public void loadTasks(List<Task> loadedTasks) {
        list.clear();
        list.addAll(loadedTasks);
        updateNextId();
    }

    public void updateTasks(List<Task> loadedTasks) {
        for (Task loaded : loadedTasks) {
            int index = list.indexOf(loaded);

            if (index != -1) {
                list.set(index, loaded);
            } else {
                list.add(loaded);
            }
        }
        updateNextId();
    }

    private void updateNextId() {
        int maxId = 0;
        for (Task task : list) {
            if (task.getId() > maxId) {
                maxId = task.getId();
            }
        }
        nextId = maxId + 1;
    }
}
