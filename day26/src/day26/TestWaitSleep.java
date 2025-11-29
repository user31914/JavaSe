package day26;

import java.util.concurrent.TimeUnit;

public class TestWaitSleep {
    static final Object lock = new Object();
    public static void main(String[] args) throws InterruptedException {
        Thread t1=new Thread(()-> {
            synchronized (lock) {
                System.out.println("线程1执行");
                try {
                    //lock.wait(2000);
                    TimeUnit.SECONDS.sleep(2);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("线程1继续执行");
            }
        });
        t1.start();
        TimeUnit.SECONDS.sleep(1);
        synchronized (lock) {
            System.out.println("主线程执行");
        }
    }
}
