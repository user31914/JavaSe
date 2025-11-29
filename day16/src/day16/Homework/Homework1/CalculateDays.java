package day16.Homework.Homework1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class CalculateDays {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String todaySt=formatter.format(today);
        System.out.println("今天是日期是："+todaySt);
        String brithStr="2002-12-20";
        LocalDate brithDate=LocalDate.parse(brithStr,formatter);
        System.out.println("出生日期是："+brithStr);
        long days= ChronoUnit.DAYS.between(brithDate,today);
        System.out.println("从出生一共活了"+days+"天");



    }
}
