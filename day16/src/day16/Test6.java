package day16;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class Test6 {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println(today);
        LocalDate date = LocalDate.of(2002, 12, 20);
        Period p= Period.between(date, today);
        int year =p.getYears() ;//获取单独年份比较
        int month = p. getMonths() ;//获取单独月份比较
        int day = p.getDays();//获取单独天数比较
        System.out.println(year);
        System.out.println(month);
        System.out.println(day);

        //计算两个日期相差的天数1
        long t=ChronoUnit.DAYS.between(date, today);
        System.out.println(t);

        //计算两个日期相差的天数2
        long t1=today.toEpochDay()-date.toEpochDay();
        System.out.println(t1);
    }
}
