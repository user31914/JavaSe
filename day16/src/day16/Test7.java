package day16;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Test7 {
    public static void main(String[] args) {
        LocalDateTime ldt=LocalDateTime.now();
        System.out.println(ldt);
        LocalDateTime ldt1=LocalDateTime.of(2024,12,20,12,20,20);
        Duration d= Duration.between(ldt1,ldt);
        System.out.println(d.toDays());//计算两个时间相差的天数
        System.out.println(d.toHours());//计算两个时间的小时数

        //计算方式2
        long t=ldt.until(ldt1, ChronoUnit.YEARS);//两个时间相差的年数
        System.out.println(t);

        //计算方式3
       long time= ChronoUnit.DAYS.between(ldt1, ldt);//两个数相差的天数
        System.out.println(time);
    }
}
