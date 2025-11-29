package day27.HomeWork3;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public class SimulatedShopping {
    static int num = 1;

    public static void main(String[] args) throws InterruptedException {
//2.现有三个线程，一个线程实现“购买商品下单”，一个线程实现“使用微信付款”，一个线程
// 实现“个人帐户积分”，三个线程必须按顺序依次执行，用户要完成三次买购商品的操作，

        Thread t3 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                LockSupport.park();
                System.out.println(Thread.currentThread().getName() + "第" + i + "次查积分");
            }
        }, "个人账户积分线程");
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                LockSupport.park();
                System.out.println(Thread.currentThread().getName() + "第" + i + "支付");
                LockSupport.unpark(t3);
            }
        }, "微信支付线程");
        Thread t1 = new Thread(() -> {
            while (num <= 3) {
                System.out.println(getName() + "第" + (num++) + "次在买商品");
                LockSupport.unpark(t2);
                try {
                    TimeUnit.MILLISECONDS.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "购买商品线程");
        t3.start();
        t2.start();
        t1.start();
    }

    public static String getName() {
        return Thread.currentThread().getName();
    }
}
