package day27.HomeWork;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SimulatedAttack {
    static boolean isProduct = false;
    public static void main(String[] args) {
        //1.使用ReentrantLock可重入锁，完成：两个线程，
        // 一个生产超级兵，一个攻击防御塔，要求按顺序执行，生产小兵的线程必须先执行。
        ReentrantLock lock = new ReentrantLock();
        Condition aCondition = lock.newCondition();
        Thread t1 = new Thread(() -> {
            try {
                lock.lock();
               if(!isProduct) {
                   aCondition.await();
               }
                System.out.println("有小兵生产,"+Thread.currentThread().getName()+"攻击防御塔");
            } catch (InterruptedException e) {
                //throw new RuntimeException(e);
            } finally {
                lock.unlock();
            }
        }, "攻击防御塔线程");
        Thread t2 = new Thread(() -> {
           try{
               lock.lock();
               System.out.println(Thread.currentThread().getName()+"正在生产小兵");
               try {
                   TimeUnit.SECONDS.sleep(1);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               isProduct=true;
               aCondition.signal();
           }
           finally{
               lock.unlock();
           }
        },"生产小兵线程");
          t1.start();
          t2.start();

    }
}
