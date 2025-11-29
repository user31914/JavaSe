package day27.HomeWork;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Test {
    public static void main(String[] args) {
        ScheduledExecutorService se = Executors.newScheduledThreadPool(3);
        se.schedule(()->{
            System.out.println("执行任务1");
        },2, TimeUnit.SECONDS);
        se.scheduleAtFixedRate(()->{
            System.out.println("执行任务2");
        },2,1,TimeUnit.SECONDS);
       // se.shutdown();
    }
}
