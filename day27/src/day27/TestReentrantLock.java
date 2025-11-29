package day27;

import java.util.concurrent.locks.ReentrantLock;

public class TestReentrantLock {
    public static void main(String[] args) throws InterruptedException {
        ReentrantLock lock = new ReentrantLock();
       Thread t1 = new Thread(() -> {
           try{
               System.out.println("最先上锁");
               lock.lock();
               int index=1;
               while(index<10){
                   try{
                       lock.lock();
                       System.out.println("第"+(++index)+"次上锁");
                   }
                   finally {
                       lock.unlock();
                       System.out.println("第"+(index)+"次解锁");
                   }
               }
           }
           finally {
               System.out.println("最后解锁");
               lock.unlock();
           }
       });
       Thread t2 = new Thread(() -> {
           try {
               lock.lock();
               System.out.println("线程2上锁");
           }
           finally{
               lock.unlock();
               System.out.println("线程2解锁");
           }
       });
       t1.start();
       t1.join();
       t2.start();
    }
}
