package day16;

import java.text.ParseException;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class WanCalendar {
    public static void main(String[] args) throws ParseException {
        for(int i=1;i<=12;i++){
            System.out.println(getCal(2025,i));
        }

    }
    public static String getCal(int year, int month) throws ParseException {
        StringBuffer sb = new StringBuffer();
        sb.append(year+"年 "+month+"月"+"\n");
        sb.append("日\t一\t二\t三\t四\t五\t六").append("\n");
       Calendar cal = Calendar.getInstance();
       cal.set(year, month-1,1);
       int week=cal.get(Calendar.DAY_OF_WEEK);//1
       for(int i=1;i<week;i++){
           sb.append("\t");
       }
        int dayCount=getMaxDay(year,month);
       // System.out.println("天数"+dayCount);
        for(int i=1;i<=dayCount;i++){
            if((i+week-1)%7==0){
                sb.append(i).append("\n");
            }
            else{
                sb.append(i).append("\t");
            }
        }
        return sb.toString();
    }

    public static int getMaxDay(int year, int month) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                    GregorianCalendar cal = new GregorianCalendar();
                    return cal.isLeapYear(year)? 29 : 28;
        }
        return -1;
    }
}
