package day16;

import java.time.LocalDate;

public class Test2 {
    public static void main(String[] args) {
        LocalDate ld=LocalDate.now();
        System.out.println(ld);
       ld= ld.withYear(2018)//修改年份为2018
               .withMonth(2)//修改月份为2月
               .withDayOfMonth(8);//修改一个月的第几天为第二天
        System.out.println(ld);

        ld= ld.withDayOfYear(300);//修改日期为这个月的第300天
        System.out.println(ld);
    }
}
