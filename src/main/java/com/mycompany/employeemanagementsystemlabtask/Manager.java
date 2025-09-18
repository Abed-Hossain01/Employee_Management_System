package com.mycompany.employeemanagementsystemlabtask;

public class Manager extends Employee{
    int teamSize;
    String Department;

    
    Manager(String name, int EmplopeeID, double salary, int teamSize, String Department) {
        super(name, EmplopeeID, salary);
        this.teamSize = teamSize;
        this.Department = Department;
    }

    @Override
    void work() {
        System.out.println(name + " is managing the " + Department + " department with a team of " + teamSize + " members.");
    }
    @Override
         void PrintDetails(){
         System.out.println("name : "+name);
         System.out.println("EmplopeeID : "+EmplopeeID);
         System.out.println("salary : "+salary);
         System.out.println("teamSize : "+teamSize);
         System.out.println("Department : "+Department);
    }
    void evaluateTeam(){
        System.out.println(name + " is evaluating team performance.");
    }

    void conductMeeting(){
        System.out.println(name + " is conducting a team meeting.");
    }
}
