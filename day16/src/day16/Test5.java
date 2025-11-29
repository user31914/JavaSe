package day16;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Test5 {
    public static void main(String[] args) {
        //将LocalDate转换成字符串格式
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy年MM月dd日");
        LocalDate ld=LocalDate.now();
        System.out.println(dtf.format(ld));

        //将LocalDateTime类型的值转换成字符串String格式
        LocalDateTime ldt=LocalDateTime.now();
        dtf=DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm:ss");
        System.out.println(dtf.format(ldt));
        //将时间戳转换成字符串日期格式
        long x=System.currentTimeMillis();//先获得一个时间戳
        //用localdatetime的ofInstant()方法将时间Instant转成localdatetime类型
        LocalDateTime ldt2=LocalDateTime.ofInstant(Instant.ofEpochMilli(x),
                ZoneId.systemDefault());
        System.out.println(dtf.format(ldt2));
        //将字符解析成日期
        dtf=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String t="2002-12-20";
        System.out.println(LocalDate.parse(t, dtf));
        //将字符解析成日期和时间
        String t1="2002-12-20 19:10:10";
        dtf=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println(LocalDateTime.parse(t1, dtf));

    }
}
