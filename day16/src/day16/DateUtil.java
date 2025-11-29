package day16;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {
    public static void main(String[] args) {
//        System.out.println(getSystemDate());
//        System.out.println(getDateTme());
//        System.out.println(getTime());
     //   System.out.println(getDate("E").replace("周", "星期"));
        String date="2025-9-7";
        System.out.println(getdate(date));
    }
    public static String  getSystemDate(){
        DateFormat df=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return df.format(new Date());
    }
    public static String  getDateTme(){
        DateFormat df=new SimpleDateFormat("yyyy-MM-dd");
        return df.format(new Date());
    }
    public static String  getTime(){
        DateFormat df=new SimpleDateFormat("HH:mm:ss");
        return df.format(new Date());
    }
    public static String  getDate(String patten){
        DateFormat df=new SimpleDateFormat(patten);
        return df.format(new Date());
    }

    public static Date getdate(String date){
        DateFormat df=new SimpleDateFormat("yyyy-MM-dd");
        try {
           return df.parse(date);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
