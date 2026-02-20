package org.rtxrassel;

import java.time.LocalDate;
import java.time.Period;

public class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;


    public Employee(String name,double salary,LocalDate hireDate){
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

   public void showDetails(){
        LocalDate currentDate = LocalDate.now();
        Period difference = Period.between(hireDate,currentDate);
        System.out.println("Employee Name: "+name+"\nEmployee Salary: "+salary);
        System.out.println("Working Duration\nDay: "+difference.getDays()+"\nMonth: "+difference.getMonths()+"\nYears: "+difference.getYears());
   }

}
