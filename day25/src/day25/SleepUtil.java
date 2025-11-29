package day25;

import java.util.concurrent.TimeUnit;

public class SleepUtil {
    public static void sleep(double second)  {
        try {
            TimeUnit.MILLISECONDS.sleep((int)(second*1000));
        } catch (InterruptedException e) {
            System.out.println("子线程被打断");
            throw new RuntimeException(e);
        }
    }
}
