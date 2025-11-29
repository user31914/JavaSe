package day27;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class Test1 {
    public static void main(String[] args) throws InterruptedException {
        ReentrantLock lock = new ReentrantLock();
        Thread t1 = new Thread(() -> {
            try {
                System.out.println("t1获取到锁");
                lock.lock();
            } finally {
                //System.out.println("t1把锁打开");
                //lock.unlock();
            }
        });
        t1.start();
        TimeUnit.MILLISECONDS.sleep(300);
        Thread t2 = new Thread(() -> {
            try {
                System.out.println("t2尝试获取到锁");
                //lock.lock();不可被打断
                lock.lockInterruptibly();//可以被打断
            } catch (InterruptedException e) {
                System.out.println("t2被中断");
                return;
                // throw new RuntimeException(e);
            }
            try {
                System.out.println("t2获取到锁");
            } finally {
                lock.unlock();
            }
        });
        t2.start();
        TimeUnit.MILLISECONDS.sleep(500);
        if (t2.isAlive()) {
            System.out.println("执行中断操作");
            t2.interrupt();
        } else {
            System.out.println("t2执行完成");
        }
    }
}
