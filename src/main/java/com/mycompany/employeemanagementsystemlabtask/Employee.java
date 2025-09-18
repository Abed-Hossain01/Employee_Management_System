
package com.mycompany.employeemanagementsystemlabtask;

/**
 *
 * @author abedhossain
 */
public class Employee {
    
    String name;
    int EmplopeeID;
    double salary;

    Employee(String name, int EmplopeeID, double salarz) {
        this.name = name;
        this.EmplopeeID = EmplopeeID;
        this.salary = salary;
    }

    void work() {
    System.out.println(name + " is performing general employee tasks.");
    }

    void calculateBonus(double performanceRating) {
        double bonus = salary * (0.1 * performanceRating);
        System.out.println(name +"'s bonus is "+ bonus +" taka");
       
    }
    
    void PrintDetails(){
         System.out.println("name : "+name);
         System.out.println("EmplopeeID : "+EmplopeeID);
         System.out.println("salary : "+salary);
    }
}
