package day27;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Test4 {
    static final ReentrantLock lock = new ReentrantLock();
    static boolean b=false;//李白执行的条件
    static boolean a=false;//杜甫执行的条件
    static Condition  bCondition = lock.newCondition();//李白等待的房间
    static Condition  aCondition = lock.newCondition();//杜甫等待的房间
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(()->{
            lock.lock();
            try {
                System.out.println(getName() + "是否拿到工资:" + b);
                while (!b) {
                    System.out.println(getName() + "没有拿到工资，睡觉");
                    try {
                        // TimeUnit.SECONDS.sleep(2);
                        //lock.wait();
                        bCondition.await();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(getName() + "真的是否拿到工资:" + b);
                if (b) {
                    System.out.println(getName() + "拿到工资，继续工作");
                }

            }
            finally{
                lock.unlock();
            }
        },"员工李白");

        t1.start();
        Thread t2 = new Thread(()-> {
            try {
                lock.lock();
                System.out.println(getName() + "是否拿到工资:" + a);
                while (!a) {
                    System.out.println(getName() + "没有拿到工资，睡觉");

                    try {
                        // TimeUnit.SECONDS.sleep(2);
                       // lock.wait();
                        aCondition.await();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(getName() + "真的是否拿到工资:" + a);
                if (a) {
                    System.out.println(getName() + "拿到工资，继续工作");
                }

            }
            finally {
                lock.unlock();
            }
        },"员工杜甫");

        t2.start();

        TimeUnit.SECONDS.sleep(2);

        new  Thread(()->{
            try {
                 lock.lock();
                System.out.println("老板来给杜甫送工资了");
                a=true;//给杜甫发工资
               aCondition.signal();//唤醒杜甫
            }
            finally {
                lock.unlock();
            }
        }).start();
        new  Thread(()->{
            try {
                lock.lock();
                System.out.println("老板来给李白送工资了");
                b=true;//给李白发工资
                bCondition.signal();//唤醒李白
            }
            finally {
                lock.unlock();
            }
        }).start();


    }
    public static String getName(){
        return Thread.currentThread().getName();
    }
}
