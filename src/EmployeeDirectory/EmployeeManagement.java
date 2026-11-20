package EmployeeDirectory;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeManagement em = new EmployeeManagement();

        boolean flag = true ;

        while(flag)
        {
            System.out.println("press 1 to add the employee details ");
            System.out.println("press 2 to search employee details ");
            System.out.println("press 3 to update the employee details ");
            System.out.println("press 4 to delete the employee details");
            System.out.println("press 5 to display the employee details ");
            System.out.println("press 6 to exit the system ");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1 : em.addEmployee();
                    break ;

                case 2 : em.searchEmployee();
                    break ;

                case 3 : em.updateEmployee();
                    break ;

                case 4 : em.deleteEmployee();
                    break ;

                case 5 : em.displayAllEmployees();
                    break ;

                case 6 : flag = false ;
                    System.out.println("Thank You!!!");
                    break ;

                default:
                    System.out.println("Invalid input");

            }
        }

    }

    ArrayList<Employee> employees = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    public void addEmployee() {
        System.out.print("Enter your EmployeeID : ");
        int eid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter your Name : ");
        String ename = sc.nextLine();

        System.out.print("Enter your Department : ");
        String department = sc.nextLine();

        System.out.print("Enter your Salary : ");
        double salary = sc.nextDouble();


        Employee e = new Employee(eid, ename, department, salary);
        employees.add(e);
        System.out.println("Successfully Added");
    }

    public void searchEmployee() {
        System.out.print("Enter the ID ");
        int ID = sc.nextInt();
        boolean flag = false;

        for (int i = 0; i < employees.size(); i++) {

            if (ID == employees.get(i).getEid()) {
                flag = true;
                Employee emp = employees.get(i);
                System.out.println("Entered Employee ID details : ID : " + emp.getEid() + " Name : " + emp.getEname() + " Dept : " + emp.getDepartment() + " Salary : " + emp.getSalary());
                break;
            }
        }
        if (flag == false)
            System.out.println("Employee Not Found");
    }

    public void updateEmployee() {
        System.out.println("Enter the Id : ");
        int ID = sc.nextInt();
        boolean flag = false;

        for (int i = 0; i < employees.size(); i++) {

            if (ID == employees.get(i).getEid()) {
                flag = true;
                Employee emp = employees.get(i);

                int choice;

                do {
                    System.out.println("1. Update Name");
                    System.out.println("2. Update Department");
                    System.out.println("3. Update Salary");
                    System.out.println("4. Exit");

                    System.out.println("Enter your choice: ");
                    choice = sc.nextInt();

                    switch (choice) {

                        case 1:
                            sc.nextLine();
                            System.out.print("Enter new name : ");
                            String newName = sc.nextLine();
                            emp.setEname(newName);
                            System.out.println(" Name updated successfully");
                            break;

                        case 2:
                            sc.nextLine();
                            System.out.print("Enter new Department : ");
                            String newDept = sc.nextLine();
                            emp.setDepartment(newDept);
                            System.out.println("Department updated successfully");
                            break;

                        case 3:
                            System.out.print("Enter new Salary : ");
                            double newSal = sc.nextDouble();
                            emp.setSalary(newSal);
                            System.out.println("Salary updated successfully");
                            break;

                        case 4:
                            System.out.println("ThankYou :)");
                            break;

                        default:
                            System.out.println("Invalid Choice");

                    }
                } while (choice != 4);

            }
        }
        if (flag == false)
            System.out.println("Employee Not Found");
    }

    public void deleteEmployee(){
        System.out.println("Enter the Id : ");
        int ID = sc.nextInt();
        boolean flag = false;

        for (int i = 0; i < employees.size(); i++) {

            if (ID == employees.get(i).getEid()) {
                flag = true;
                employees.remove(i);
                System.out.println("Employee deleted successfully");
                break;
            }
        }
        if(flag == false)
            System.out.println("Employee Not Found");
    }

    public void displayAllEmployees(){
        if(employees.isEmpty()) {
            System.out.println("No Employees Found");
        }
        else
            for (Employee emp : employees) {
                System.out.print("ID: " + emp.getEid()+", ");
                System.out.print("Name: " + emp.getEname()+", ");
                System.out.print("Department: " + emp.getDepartment()+", ");
                System.out.print("Salary: " + emp.getSalary()+"\n");
            }
        }
    }
