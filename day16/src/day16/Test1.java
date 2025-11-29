package day16;

import java.time.LocalDateTime;

public class Test1 {
    public static void main(String[] args) {
        LocalDateTime ldt = LocalDateTime.now();
        System.out.println(ldt);
        int year = ldt.getYear();//获取年份
        System.out.println(year);
        int month=ldt.getMonth().getValue();//获取月份
        System.out.println(month);
        int day=ldt.getDayOfMonth();//获取在一个月第几天
        System.out.println(day);
        int week=ldt.getDayOfWeek().getValue();//获取一个星期第几天
        System.out.println(week);
        int hour=ldt.getHour();//获取小时
        System.out.println(hour);
        int minute=ldt.getMinute();//获取分钟
        System.out.println(minute);
    }
}
