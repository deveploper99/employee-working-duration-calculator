package org.rtxrassel;

import java.time.LocalDate;
import java.time.Period;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//        LocalDate hireDate = LocalDate.of(2020,8,23);
//        LocalDate currentDate = LocalDate.now();
//
//        Period difference = Period.between(hireDate,currentDate);
//        System.out.println("Years: "+difference.getYears()+"\nMonth: "+difference.getMonths()+"\nDay: "+difference.getDays());
        Employee em1 = new Employee("Rassel Hassan",3400.0,LocalDate.of(2021,2,23));
        em1.showDetails();
    }
}
