package day16.Homework.Homework3;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IncreaseSalary {
    public static void main(String[] args) {
        Employee e1 = new Employee("李白", LocalDate.of(2018, 2, 4), 8000);
        Employee e2 = new Employee("杜甫", LocalDate.of(2016, 5, 6), 12000);
        Employee e3 = new Employee("白居易", LocalDate.of(2014, 4, 10), 10000);
        Employee e4 = new Employee("陆游", LocalDate.of(2016, 10, 11), 9000);
        Employee[]employees = {e1, e2, e3, e4};
        for(Employee employee : employees){
            System.out.println(employee.getName()+"入职时间为:"+employee.getJoinTime()+
                    ",工作时间为:"+months(employee.getJoinTime())+"月,现在的工资为:"+CalculateSalary(employee));
        }
    }

    public static int months(LocalDate date) {
        LocalDate today = LocalDate.now();//现在时间
        int months = (int) ChronoUnit.MONTHS.between(date, today);
        return months;
    }
    public static int CalculateSalary(Employee employee) {
         int m=months(employee.getJoinTime());
         return m>=100?employee.getSalary()+1000:employee.getSalary();
    }
}
