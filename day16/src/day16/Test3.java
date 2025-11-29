package day16;

import java.time.LocalDateTime;

public class Test3 {
    public static void main(String[] args) {
        LocalDateTime ldt = LocalDateTime.now();
        System.out.println(ldt);
        ldt = ldt.plusDays(1);//1天后的时间
        System.out.println(ldt);
        ldt=ldt.minusDays(1);//1天前的时间
        System.out.println(ldt);
        ldt=ldt.plusYears(1);//1年后的时间
        System.out.println(ldt);
        ldt=ldt.minusMonths(1);//1个月之前的时间
        System.out.println(ldt);
        ldt=ldt.plusWeeks(2);//两周后的时间
        System.out.println(ldt);
        ldt=ldt.plusHours(2);//两小时之后的时间
        System.out.println(ldt);
    }
}
