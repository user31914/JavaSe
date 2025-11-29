package day26;

import java.util.concurrent.TimeUnit;

public class Test2 {
    static boolean flag = true;
    public static void main(String[] args) throws InterruptedException {
        new Thread(()->{
            while(flag){

            }
        }).start();
        TimeUnit.SECONDS.sleep(1);
        System.out.println("主线程将flag设置为false");
        flag = false;
    }
}
 //System.out.println("线程正在执行");