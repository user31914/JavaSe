package day16;

import java.util.Date;

public class DateTest {
    public static void main(String[] args) {
        Date date = new Date(System.currentTimeMillis()-1000*60*60*24);
        System.out.println(date);//Sun Sep 07 15:52:20 CST 2025  CST :china standard time
    }
}
