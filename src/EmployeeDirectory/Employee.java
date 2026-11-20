package EmployeeDirectory;


public class Employee {

    private int eid;
    private String ename;
    private String department;
    private double salary;


    Employee(int eid, String ename, String department, double salary){

        this.eid = eid;
        this.ename = ename;
        this.department = department;
        this.salary = salary;

    }

    //Getters

    public int getEid(){
        return this.eid;
    }

    public String getEname(){
        return this.ename;
    }

    public String getDepartment(){
        return this.department;
    }

    public  double getSalary(){
        return this.salary;
    }


    //setters

    public void setEid(int eid){
        this.eid = eid;
    }

    public void setEname(String ename){
        this.ename = ename;
    }

    public void setDepartment(String department){
        this.department = department;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

}
