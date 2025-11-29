package day27.HomeWork3;

import java.util.concurrent.locks.LockSupport;

public class SimulatedAttack {
    public static void main(String[] args) {
        //完成：两个线程，一个生产超级兵，一个攻击防御塔，要求按顺序执行，生产小兵的线程必须先执行。

        Thread t1=new Thread(()->{
            LockSupport.park();
            System.out.println(Thread.currentThread().getName()+"攻击防御塔");
        },"攻击防御塔的线程");
        Thread t2=new Thread(()->{
            System.out.println(Thread.currentThread().getName()+"生产小兵");
            LockSupport.unpark(t1);
        },"生产小兵的线程");
        t1.start();
        t2.start();
    }
}
