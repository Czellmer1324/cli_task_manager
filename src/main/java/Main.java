void main() {
    UserManager manager = new UserManager();
    IO.println("Hello, " + manager.getUserName() + "! Welcome to your task manager! Please select an option!");
    manager.printChoices();
}
