package day26.HomeWork;

import java.util.concurrent.TimeUnit;

public class SimulateEnterAndExitCave {
    static final Object cave=new Object();
    public static void main(String[] args) {
        Thread t1 = byCave("李白");
        Thread t2 = byCave("杜甫");
        Thread t3 = byCave("白居易");
//        t1.setPriority(4);
//        t2.setPriority(6);
//        t2.setPriority(5);
        t1.start();
        t2.start();
        t3.start();
    }
    public static Thread byCave(String name){
        return  new Thread(()->{
            synchronized (cave){
                System.out.println(getName()+"进入山洞");
                try {
                    TimeUnit.SECONDS.sleep(5);
                } catch (InterruptedException e) {

                }
                System.out.println(getName()+"通过山洞");
            }
        },name);

    }
    public static String getName(){
        return Thread.currentThread().getName();
    }
}
