import java.io.Serializable;
import java.util.ArrayList;

public class User implements Serializable {
    private final String name;
    private final ArrayList<Task> tasks;

    public User(String name) {
        this.name = name;
        this.tasks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void deleteTask(int taskNum) {
        tasks.remove(taskNum);
    }

    public boolean noTasks() {
        return tasks.isEmpty();
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public Task getTask(int taskNum) {
        return tasks.get(taskNum);
    }

    public int getTaskNum() {
        return tasks.size();
    }

    public void printTasksNames() {
        int size = tasks.size();
        for (int i = 0; i < size; i++) {
            IO.println(i+1 + ": " + tasks.get(i).getTaskName());
        }
    }

    public void printFullTasks() {
        for (int i = 0; i < tasks.size(); i++) {
            IO.println(String.format("Task %d: %s", i+1, tasks.get(i).getTaskName()));
            IO.println(String.format("\tInfo: %s\n", tasks.get(i).getTaskInfo()));
        }
    }
}
