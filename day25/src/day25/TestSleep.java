package day25;

import java.util.concurrent.TimeUnit;

public class TestSleep {
    public static void main(String[] args) throws InterruptedException {
         Thread t1= new Thread(()->{
            System.out.println("子线程开始");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("子线程被干扰");
                throw new RuntimeException(e);
            }
            System.out.println("子线程结束");
        });
        t1.start();
        System.out.println(t1.getState());
        //Thread.sleep(500);
        TimeUnit.MILLISECONDS.sleep(500);
        System.out.println(t1.getState());
        t1.interrupt();
        System.out.println(t1.getState());
        t1.join();
        System.out.println(t1.getState());
    }
}
