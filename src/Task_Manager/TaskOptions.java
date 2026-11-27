package Task_Manager;

public class TaskOptions {

        public static void main(String[] args) {

            TaskManager tm = new TaskManager();

            int choice;

            do {

                System.out.println("\n*======* TASK MANAGER *======*");
                System.out.println("1. Add Task");
                System.out.println("2. Display All Tasks");
                System.out.println("3. Search Task");
                System.out.println("4. Update Task");
                System.out.println("5. Delete Task");
                System.out.println("6. Mark Task as Completed");
                System.out.println("7. Exit");

                System.out.print("Enter Your Choice: ");
                choice = tm.sc.nextInt();

                switch (choice) {

                    case 1:
                        tm.addTask();
                        break;

                    case 2:
                        tm.displayAllTasks();
                        break;

                    case 3:
                        tm.searchTask();
                        break;

                    case 4:
                        tm.updateTask();
                        break;

                    case 5:
                        tm.deleteTask();
                        break;

                    case 6:
                        tm.markCompleted();
                        break;

                    case 7:
                        System.out.println("Thank You :)");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 7);

            tm.sc.close();
        }
}
