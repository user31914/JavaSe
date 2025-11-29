package day16;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class CalendarTest {
    public static void main(String[] args) throws ParseException {
        Calendar cal=Calendar.getInstance();//先获得一个calendar对象
        //calendar转成date
        Date date=cal.getTime();
        System.out.println(date);

        //date转成calendar
        DateFormat df=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date time= df.parse("2022-09-07 17:24:30");
        cal.setTime(time);

        //calendar的一些方法
        int year=cal.get(Calendar.YEAR);
        int month=cal.get(Calendar.MONTH);
        int day=cal.get(Calendar.DAY_OF_MONTH);
        int hour=cal.get(Calendar.HOUR_OF_DAY);
        int minute=cal.get(Calendar.MINUTE);
        int second=cal.get(Calendar.SECOND);
        System.out.println(year+" "+month+" "+day+" "+hour+" " +minute+" "+second);

        GregorianCalendar cal1=new GregorianCalendar(year,month,day,hour,minute,second);
        System.out.println(cal1.isLeapYear(cal1.get(Calendar.YEAR)));

    }
}
