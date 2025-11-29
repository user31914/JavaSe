package day16.Homework;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class KonwlegeTest {
    public static void main(String[] args) throws ParseException {
        LocalDate today = LocalDate.now();
        int year = today.getYear();
        int month = today.getMonthValue();
        int day = today.getDayOfMonth();
        DateTimeFormatter dtf=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        System.out.println(LocalDate.parse("2025-09-08", dtf));

        LocalDateTime ldt=LocalDateTime.of(2025,9,1,13,30,30);
        dtf=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println(dtf.format(ldt));
     //localdate转date
     Instant in= today.atStartOfDay(ZoneId.systemDefault()).toInstant();
        Date date=Date.from(in);
     //localtimedate转date
        Instant in1=  ldt.atZone(ZoneId.systemDefault()).toInstant();
        Date date1=Date.from(in1);

        //date转localdate
        Date date2=new Date();
        LocalDate ld1= date2.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        //date转localtimedate同理

        Instant in2=Instant.ofEpochMilli(System.currentTimeMillis());
        System.out.println(in2.atZone(ZoneId.systemDefault()).toLocalDateTime());

        //calendar转成date
        Calendar calendar=Calendar.getInstance();
        Date date3= calendar.getTime();

        //date转成calendar
        Date date4=new Date();
        calendar.setTime(date3);

        Date date5=new Date();
        DateFormat df=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println(df.format(date5));
        df.parse("2025-10-10 10:10:10");


    }
}
