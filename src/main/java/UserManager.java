import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class UserManager {
    private final Scanner sc = new Scanner(System.in);
    private final ArrayList<Integer> choices = new ArrayList<>(Arrays.asList(1,2,3,4,5));
    private final String fileName = "./src/userData.ser";
    private final User user;

    public UserManager() {
        this.user = loadUser();
    }

    public void printChoices() {
        IO.println("1. Add a Task\n2. View Current Tasks\n3. Edit a task\n4. Delete a Task\n5. Exit Task Manager");
        getUserChoice();
    }

    public String getUserName() {
        return user.getName();
    }

    // Used to receive user input for which choice they want to make for the app
    private void getUserChoice() {
        int choice;

        try {
            IO.print("Selection: ");
            choice = sc.nextInt();
            if (choices.contains(choice)) {
                sc.nextLine();
                selectOption(choice);
            } else {
                IO.println("\nPlease make a valid selection!");
                printChoices();
            }
        } catch (Exception e) {
            sc.next();
            IO.println("\nPlease make a valid selection!");
            printChoices();
        }
    }

    // Used to load the user from the file, will create one if the file is empty
    private User loadUser() {
        User user = null;
        File file = new File(fileName);

        if (file.length() == 0) {
            user = createUser();
        } else {
            try(FileInputStream fileIn = new FileInputStream(fileName);
                ObjectInputStream in = new ObjectInputStream(fileIn)) {

                user = (User) in.readObject();
            } catch (IOException | ClassNotFoundException e) {
                IO.println("Something went wrong");
                System.exit(1);
            }
        }

         return user;
    }

    // Used to create a user if there is no user saved within the file
    private User createUser() {
        IO.println("Hello! We will need to create a profile for you to store tasks!");
        IO.print("Please enter your name: ");
        String name = sc.nextLine();
        return new User(name);
    }

    private void selectOption(int select) {
        switch (select) {
            case 1 -> createTask();
            case 2 -> viewTasks();
            case 3 -> editTask();
            case 4 -> deleteTask();
            case 5 -> exitApp();
        }
    }

    // Saves the user when the program closes
    private void saveUser() {
        try(FileOutputStream fileOut = new FileOutputStream(fileName);
        ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(user);
            IO.println("User saved successfully!");
        } catch (IOException e) {
            IO.println("Something went wrong");
            e.printStackTrace();
            System.exit(1);
        }
    }

    private void createTask() {
        //TODO: make person input their task they want to create.
        IO.println("\nLet's create a task!");
        IO.print("Please enter a name for this task: ");
        String taskName = sc.nextLine();
        IO.println("Please enter additional info about this task: ");
        String taskInfo = sc.nextLine();
        user.addTask(new Task(taskName, taskInfo));
        IO.println("Task created successfully!\n");
        printChoices();
    }

    private void viewTasks() {
        if (user.noTasks()) {
            IO.println("You currently have no tasks! Please create one to view tasks\n");
            printChoices();
        } else {
            user.printFullTasks();

            IO.print("Press enter to continue");
            sc.nextLine();
            printChoices();
        }
    }

    private void editTask() {
        int taskNum = getTaskChoice("edit");
        Task task = user.getTask(taskNum);
        IO.println("Current task name is: " + task.getTaskName());
        IO.println("Current task info is: " + task.getTaskInfo());

        IO.println("\nPlease enter what you would like the new name to be: ");
        String newName = sc.nextLine();
        IO.println("\nPlease enter what you would like the new info to be: ");
        String newInfo = sc.nextLine();

        task.setTaskName(newName);
        task.setTaskInfo(newInfo);

        IO.println("The task has been successfully updated!\n");
        printChoices();
    }

    private int getTaskChoice(String operation) {
        int size = user.getTaskNum();
        user.printTasksNames();

        int choice;
        while (true) {
            IO.print(String.format("Please select the task you would like to %s (enter the number): ", operation));
            try {
                choice = sc.nextInt();
                if (choice >= 1 && choice <= size) {
                    sc.nextLine();
                    break;
                } else {
                    IO.println(String.format("Please enter a value between 1 and %d\n", size));
                }
            } catch (Exception e) {
                IO.println("Please enter a numerical value.\n");
                sc.nextLine();
            }
        }

        return choice - 1;
    }

    private void deleteTask() {
        int taskNum = getTaskChoice("delete");
        IO.println("Are you sure you want to delete this task? Enter YES if you are sure.");
        String sure = sc.nextLine();

        if (sure.equalsIgnoreCase("yes")) {
            user.deleteTask(taskNum);
            IO.println("Task has been deleted.\n");
            printChoices();
        } else {
            IO.println("No task has been deleted");
            printChoices();
        }
    }

    private void exitApp() {
        saveUser();
        IO.println("Goodbye!");
        System.exit(0);
    }

}
