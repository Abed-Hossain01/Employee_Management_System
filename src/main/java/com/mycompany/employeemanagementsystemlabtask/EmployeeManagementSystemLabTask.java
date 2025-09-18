package com.mycompany.employeemanagementsystemlabtask;
/**
 *
 * @author abedhossain
 */
public class EmployeeManagementSystemLabTask {

    public static void main(String[] args) {
       
        
       Employee E1 = new Employee("Abed",180,150000);
       E1.work();
       E1.PrintDetails();
       E1.calculateBonus(9.5);
        
       System.out.println();
         
       Manager M1 = new Manager("Abir",176,15000,10,"HRM Department");
       M1.PrintDetails();
       M1.conductMeeting();
       M1.evaluateTeam();
       
       System.out.println();
        
       Director D1= new Director("Rahim",150,300000,100," all Depaertment ",5);
       D1.PrintDetails();
       D1.work();
       D1.evaluateManagers();
       D1.setStrategy();
    }
}
