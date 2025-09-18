
package com.mycompany.employeemanagementsystemlabtask;
/**
 *
 * @author abedhossain
 */
public class Director extends Manager {
    
    int NumberOfDepartments;

    Director(String name, int empId, double salary, int teamSize, String department, int NumberOfDepartments) {
        super(name, empId, salary, teamSize, department);
        this.NumberOfDepartments = NumberOfDepartments;
    }
    @Override
    void PrintDetails(){
         System.out.println("name : "+name);
         System.out.println("EmplopeeID : "+EmplopeeID);
         System.out.println("salary : "+salary);
         System.out.println("teamSize : "+teamSize);
         System.out.println("Department : "+Department);
         System.out.println("Number of Departments : "+NumberOfDepartments);
    }

    @Override
    void work() {
        System.out.println(name +"is overseeing " + NumberOfDepartments + " departments and setting company strategy.");
    }

    void setStrategy() {
        System.out.println(name + " is setting the company's strategy.");
    }

    void evaluateManagers() {
        System.out.println(name + " is evaluating manager performance.");
    }
}
