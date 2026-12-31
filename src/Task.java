import java.util.Objects;

public class Task {
    private final int id;
    private final String title;
    private boolean isCompleted;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.isCompleted = false;
    }

    public Task(int id, String title, boolean isCompleted) {
        this.id = id;
        this.title = title;
        this.isCompleted = isCompleted;
    }

    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        String status = isCompleted ? "☑" : "☐";
        return status + " " + id + ": " + title;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;

        if (obj.getClass() != this.getClass()) {
            return false;
        }

        Task other = (Task) obj;

        return other.id == this.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public String toCsv() {
        return id + ";" + title + ";" + isCompleted;
    }
}