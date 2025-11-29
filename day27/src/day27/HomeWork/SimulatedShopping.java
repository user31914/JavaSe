package day27.HomeWork;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SimulatedShopping {
    static String NextThread="购买线程";
    public static void main(String[] args) {
        //2.现有三个线程，一个线程实现“购买商品下单”，一个线程实现“使用微信付款”，一个线程实现“个人帐户积分”，
        // 三个线程必须按顺序依次执行，用户要完成三次买购商品的操作，请使用可重入锁ReentrantLock完成上述操作
        ReentrantLock lock=new ReentrantLock();
        Condition buyCondition=lock.newCondition();
        Condition payCondition=lock.newCondition();
        Condition checkCondition=lock.newCondition();
         Thread t1=getThread(lock,"购买线程",buyCondition,payCondition,"购买商品下单","支付线程");
        Thread t2=getThread(lock,"支付线程",payCondition,checkCondition,"使用微信支付","账户查积分线程");
        Thread t3=getThread(lock,"账户查积分线程",checkCondition,buyCondition,"查看账户积分","购买线程");

        t1.start();
        t2.start();
        t3.start();
    }
    public static Thread getThread(ReentrantLock lock,String name,Condition thisCondition,Condition nextCondition,String doing,String nextThread){
        return new Thread(()->{
            for (int i = 1; i <=3; i++) {

                try{
                    lock.lock();
                    if(!getName().equals(NextThread)){
                        thisCondition.await();
                    }

                    System.out.println(getName()+doing);
                    NextThread=nextThread;
                    nextCondition.signal();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    lock.unlock();
                }
            }
        },name);
    }
    public static String getName(){
        return Thread.currentThread().getName();
    }
}
