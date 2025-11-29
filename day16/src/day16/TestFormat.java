package day16;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestFormat {
    public static void main(String[] args) throws ParseException {
//        DateFormat dateformat= DateFormat.getDateTimeInstance();
//        System.out.println(dateformat.format(new Date()));
        Date date = new Date();
        DateFormat df=new SimpleDateFormat("yyyy-MM-dd");
        //System.out.println(df.format(date));
        String dateStr = "2002-12-20";
        System.out.println(df.parse(dateStr));
    }
}
