package Task_Manager;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    ArrayList<Task> tasks = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    String fileName = "tasks.txt";

    public TaskManager(){
        loadTasksfromFile();
    }

    public void addTask(){
        System.out.println("Enter the Task Id : ");
        int id = sc.nextInt();
        sc.nextLine();

        for(Task t : tasks){
            if(t.getTaskId() == id) {
                System.out.println("TaskId already exists");
                return;
            }
        }
        System.out.println("Enter the title : ");
        String title = sc.nextLine();

        System.out.println("Enter the description : ");
        String description = sc.nextLine();

        Task t = new Task(id, title, description, false);

        tasks.add(t);
        saveTaskstoFile();

        System.out.println("Task added successfully");
    }

    public void displayAllTasks(){
        if(tasks.isEmpty()) {
            System.out.println("No task found");
        }
        else {
            for(Task t : tasks){
                displayTask(t);
            }
        }
    }

    public void displayTask(Task t){
        System.out.println("-------------------------");
        System.out.println("Id : " + t.getTaskId());
        System.out.println("Title : " + t.getTitle());
        System.out.println("Description : " + t.getDescription());

        if(t.isCompleted()){
            System.out.println("Status: Completed");
        }
        else System.out.println("Status: Pending");

        System.out.println("-------------------------");
    }

    public void searchTask(){
        System.out.println("Enter the Task Id : ");
        int id = sc.nextInt();

        boolean flag = false;

        for(Task t : tasks){
            if(t.getTaskId() == id){
                flag = true;
                displayTask(t);
                break;
            }
        }
        if(flag == false){
            System.out.println("Task not found");
        }
    }

    public void updateTask(){

        System.out.println("Enter the Task Id: ");
        int id = sc.nextInt();

        boolean flag = false;

        for(Task t : tasks){
            if(t.getTaskId() == id){
                flag = true;

                int choice;

                do{
                    System.out.println("1. Update Title");
                    System.out.println("2. Update Description");
                    System.out.println("3. Exit");

                    System.out.print("Enter Choice: ");
                    choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice){
                        case 1:
                            System.out.println("Enter New title: ");
                            String newtitle = sc.nextLine();

                            t.setTitle(newtitle);
                            saveTaskstoFile();

                            System.out.println("Title updated");
                            break;

                        case 2:
                            System.out.println("Enter New Description: ");
                            String newdescription = sc.nextLine();

                            t.setTitle(newdescription);
                            saveTaskstoFile();

                            System.out.println("Description  updated");
                            break;

                        case 3:
                            System.out.println("Exiting Update Menu");
                            break;

                        default:
                            System.out.println("Invalid Choice");
                    }
                }while(choice != 3);

                break;
            }
        }
        if(flag == false){
            System.out.println("Task Not Found");
        }
    }

    public void deleteTask(){
        System.out.println("Enter Task Id: ");
        int id = sc.nextInt();

        boolean flag = false;

        for(int i = 0; i < tasks.size(); i++){
            if(tasks.get(i).getTaskId() == id){
                flag = true;
                tasks.remove(i);
                saveTaskstoFile();

                System.out.println("Task Deleted Successfully");
                break;
            }
        }
        if(flag == false){
            System.out.println("Task Not Found");
        }
    }

    public void markCompleted(){
        System.out.println("Enter Task Id: ");
        int id = sc.nextInt();

        boolean flag = false;

        for(Task t : tasks){
            if(t.getTaskId() == id){

                flag = true;
                t.setCompleted(true);
                saveTaskstoFile();

                System.out.println("Task Marked as Completed");
                break;
            }
        }
        if(flag == false){
            System.out.println("Task Not Found");
        }
    }

    public void saveTaskstoFile(){

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))){

                for(Task t : tasks){

                    bw.write(t.getTaskId() + "|" +
                            t.getTitle() + "|" +
                            t.getDescription() + "|" +
                            t.isCompleted());

                    bw.newLine();
                }
        } catch (IOException e) {
            System.out.println("Error Saving Tasks");
        }
    }

    public void loadTasksfromFile(){
        File file = new File(fileName);

        if(!file.exists()){
            return;
        }

        try(BufferedReader br = new BufferedReader(new FileReader(fileName))){

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split("\\|", -1);

                if(data.length != 4){
                    continue;
                }
                 int id = Integer.parseInt(data[0]);
                 String title = data[1];
                 String description = data[2];
                 boolean status = Boolean.parseBoolean(data[3]);

                 Task t = new Task(id, title, description, status);

                 tasks.add(t);
            }
        }catch (IOException | NumberFormatException e){
            System.out.println("Error Saving Tasks");

        }
    }
}
