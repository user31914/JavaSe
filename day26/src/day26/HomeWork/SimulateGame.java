package day26.HomeWork;

import java.util.concurrent.TimeUnit;

public class SimulateGame {
    static final Object lock = new Object();
    static boolean isProduct=false;
    public static void main(String[] args) throws InterruptedException {
        //3.两个线程，一个生产超级兵，一个攻击防御塔，要求按顺序执行，生产小兵的线程必须先执行。
        Thread t1=new Thread(() ->{
            synchronized (lock) {
                while(!isProduct){
                    System.out.println("没有生产小兵,无法攻击防御塔");
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {

                    }
                }
                System.out.println(Thread.currentThread().getName()+"正在攻击防御塔");
            }
        },"攻击防御塔线程");
        Thread t2=new Thread(() ->{
            synchronized (lock) {
                System.out.println(Thread.currentThread().getName()+"正在生产小兵");
                isProduct=true;
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                lock.notify();
            }
        },"生产小兵线程");
        t1.start();
        Thread.sleep(1000);
        t2.start();
    }
}
