package day27;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class Test2 {
    public static void main(String[] args) {
        ReentrantLock lock = new ReentrantLock();
        Thread t1 = new Thread(() -> {
            System.out.println("t1尝试获取锁");
            boolean b= false;
            try {
                //尝试获取锁，等待时间最长三秒,三秒之后没有获取到锁返回失败
                //如果3秒之内获取到锁，则立即返回true
                b = lock.tryLock(3, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
               // throw new RuntimeException(e);
            }
            if(!b){
                System.out.println("t1获取锁失败");
                return;
            }
            else{
                try {
                    System.out.println("t1成功获取锁");
                }
                finally {
                    lock.unlock();
                }
            }
        });

        try{
            lock.lock();
            System.out.println("主线程获取锁");
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
//            System.out.println("主线程释放锁");
//            lock.unlock();
        }
        t1.start();
    }
}
