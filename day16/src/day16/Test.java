package day16;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Test {
    public static void main(String[] args) {
        //获取当前系统的时间和日期
        LocalDate ld = LocalDate.now();
        System.out.println(ld);
        LocalTime lt = LocalTime.now();
        System.out.println(lt);
        LocalDateTime  llt = LocalDateTime.now();
        System.out.println(llt);

        //自定义设置系统的日期和时间
        LocalDate LD1=LocalDate.of(2025,9,7);
        System.out.println(LD1);
        LocalTime lt1=LocalTime.of(19,36,30);
        System.out.println(lt1);
        LocalDateTime  LDT2=LocalDateTime.of(2025,9,7,19,35,30);
        System.out.println(LDT2);
    }
}
