package day25;

import java.util.concurrent.TimeUnit;

public class TestJoin {
    static int x=0;
    public static void main(String[] args) throws InterruptedException {
        Thread t1=new Thread(()->{
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            x=100;
        });
        t1.start();
        //t1.join();
        t1.join(500);//要不然是t1线程执行完成，要么就是等待时间到了
        System.out.println(x);
    }
}
