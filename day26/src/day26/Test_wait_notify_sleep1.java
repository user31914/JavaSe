package day26;

import java.util.concurrent.TimeUnit;

public class Test_wait_notify_sleep1 {
    static final Object lock = new Object();
    static boolean b=false;
    static boolean a=false;
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(()-> {
            synchronized (lock) {
                System.out.println(getName() + "是否拿到工资:" + b);
                while (!b) {
                    System.out.println(getName() + "没有拿到工资，睡觉");

                    try {
                        // TimeUnit.SECONDS.sleep(2);
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                    System.out.println(getName() + "真的是否拿到工资:" + b);
                    if (b) {
                        System.out.println(getName() + "拿到工资，继续工作");
                    }

            }
        },"员工李白");

        t1.start();
        Thread t2 = new Thread(()-> {
            synchronized (lock) {
                System.out.println(getName() + "是否拿到工资:" + a);
                while (!a) {
                    System.out.println(getName() + "没有拿到工资，睡觉");

                    try {
                        // TimeUnit.SECONDS.sleep(2);
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                    System.out.println(getName() + "真的是否拿到工资:" + a);
                    if (a) {
                        System.out.println(getName() + "拿到工资，继续工作");
                    }

            }
        },"员工杜甫");

        t2.start();

        TimeUnit.SECONDS.sleep(2);

        new  Thread(()->{
            synchronized (lock) {

                System.out.println("老板来送工资了");
                a=true;//给杜甫发工资
                lock.notify();//随机唤醒一个等待的线程
            }
        }).start();
        TimeUnit.SECONDS.sleep(3);
        new  Thread(()->{
            synchronized (lock) {
                System.out.println("老板来送工资了");
                b=true;//给杜甫发工资
                lock.notify();//随机唤醒一个等待的线程
            }
        }).start();


    }
    public static String getName(){
        return Thread.currentThread().getName();
    }
}
