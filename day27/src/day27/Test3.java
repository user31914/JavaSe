package day27;

import java.util.concurrent.locks.ReentrantLock;

public class Test3 {
    public static void main(String[] args) {
        ReentrantLock lock = new ReentrantLock(true);
        Fa fair=new Fa(lock);
        new Thread(fair,"t1").start();
        new Thread(fair,"t2").start();
    }
}
class Fair implements Runnable{
    static int num=0;
 private  ReentrantLock lock ;
 public Fair(ReentrantLock lock) {
     this.lock = lock;
 }
    @Override
    public void run() {

        while(num<100){
           try{
               lock.lock();
               System.out.println(Thread.currentThread().getName()+" "+num++);
           }
           finally {
               lock.unlock();
           }
        }
    }
}