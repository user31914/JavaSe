package day26;

import java.util.concurrent.TimeUnit;

public class Test_wait_notify_sleep {
    static final Object lock = new Object();
    static boolean b=false;
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(()-> {
            synchronized (lock) {
                System.out.println(getName()+"是否拿到工资:"+b);
               if(!b){
                   System.out.println(getName()+"没有拿到工资，睡觉");
               }
                try {
                   // TimeUnit.SECONDS.sleep(2);
                    lock.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(getName()+"是否拿到工资:"+b);
                if(b){
                    System.out.println(getName()+"拿到工资，继续工作");
                }
            }
        },"员工李白");
        t1.start();
        for (int i = 0; i < 4; i++) {
             new Thread(()->{
                 synchronized (lock) {
                     System.out.println(getName()+"正在工作");
                 }
             },"员工"+i).start();
        }
        TimeUnit.SECONDS.sleep(1);
       new  Thread(()->{
           synchronized (lock) {
               System.out.println("老板来送工资了");
               b=true;
               lock.notify();
           }
       }).start();

    }
    public static String getName(){
        return Thread.currentThread().getName();
    }
}
