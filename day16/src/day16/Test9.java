package day16;

import java.text.SimpleDateFormat;
import java.time.*;
import java.util.Date;

public class Test9 {
    public static void main(String[] args) {
        //将localdate转换成date
        LocalDate date = LocalDate.now();
        System.out.println(date);
        ZonedDateTime zdt=date.atStartOfDay().atZone(ZoneId.systemDefault());
        Instant instant = zdt.toInstant();
        Date d=Date.from(instant);
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
        System.out.println(sdf.format(d));

        //将localdatetime转成date
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println(localDateTime);
        ZonedDateTime zd= localDateTime.atZone(ZoneId.systemDefault());
        Date d1=Date.from(zd.toInstant());
        SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println(sdf1.format(d1));

        //将date转换成localdate
        Date d2=new Date();
       ZonedDateTime z=  d2.toInstant().atZone(ZoneId.systemDefault());
       LocalDate l =z.toLocalDate();
        System.out.println(l);

        //将date转换成localdatetime
        Date d3=new Date();
       ZonedDateTime z1=  d3.toInstant().atZone(ZoneId.systemDefault());
        System.out.println(z1.toLocalDateTime());
    }
}
