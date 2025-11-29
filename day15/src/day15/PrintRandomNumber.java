package day15;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class PrintRandomNumber {
    public static void main(String[] args) {
        //1、实现每隔2秒钟，生成一个1000以内的随机整数，打印到屏幕上

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                Random r = new Random();
                int n = r.nextInt(1000);
                System.out.println(n);
            }
        },0,2000);
    }
}
