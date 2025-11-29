package day26.HomeWork;

import java.util.concurrent.TimeUnit;

public class SimulateClass {
    public static void main(String[] args) throws InterruptedException {
        //1.使用student和teacher两个线程模拟学生和教师，
        // 其中student准备睡5秒后再上课，teacher在输出三句“上课”后，吵醒休眠的线程student。
       Thread student= new Thread(()->{
            System.out.println(Thread.currentThread().getName()+"准备睡5秒再上课");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("student被吵醒");
                //throw new RuntimeException(e);
            }
           System.out.println(Thread.currentThread().getName()+"起来上课");
       },"学生");
       student.start();

        new Thread(()->{
            System.out.println(Thread.currentThread().getName()+"进来上课");
            for(int i=1;i<=3;i++){
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+"第 "+i+" 次喊“上课”");
            }
            student.interrupt();
        },"老师S").start();
    }
}
