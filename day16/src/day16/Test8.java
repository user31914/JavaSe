package day16;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

public class Test8 {
    public static void main(String[] args) {
        LocalDate ld = LocalDate.now();
        ld=ld.with(DayOfWeek.MONDAY);//获取这周一的时间
        System.out.println(ld);
        //获取下周一的时间
        System.out.println(ld.with(TemporalAdjusters.next(DayOfWeek.MONDAY)));

        System.out.println(ld.with(TemporalAdjusters.lastDayOfMonth()));//本月最后一天
        System.out.println(ld.with(TemporalAdjusters.lastDayOfYear()));//本年最后一天
    }
}
