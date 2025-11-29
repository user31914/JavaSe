package day26;

import java.util.concurrent.TimeUnit;

public class TestWaitNotify {
    static  final   Object block =new Object();
    public static void main(String[] args) throws InterruptedException {
   Thread t1 = new Thread(() ->{
       synchronized (block) {
           System.out.println("线程1执行");
           try {
               block.wait();
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
           System.out.println("线程1继续执行");
       }

   });
        Thread t2 = new Thread(() ->{
            synchronized (block) {
                System.out.println("线程2执行");
                try {
                    block.wait(2000);//调用这个方法，会使当前线程等待，直到另一个线程调用
                    //此对象的notify()或者是notifyAll()唤醒，或者到了指定时间
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("线程2继续执行");
            }

        });
        t1.start();
        t2.start();
        TimeUnit.SECONDS.sleep(1);
        System.out.println("主线程唤醒其他线程");
        synchronized (block) {
            block.notifyAll();
        }
    }
}
