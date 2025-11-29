package day26.HomeWork;

public class SimulateGamePlus {
    static final Object lock = new Object();
    static String name="生产超级兵线程";
    public static void main(String[] args) {
        //4.有三个线程，线程1负责生产超级兵，线程2负责超级兵移动，
        // 线程3攻击防御塔，必须要按给定顺序，依次执行5次。
        Thread t1=new Thread(()->{
           for(int i=1;i<=5;i++){
               synchronized (lock) {
                   while(!name.equals(Thread.currentThread().getName())){
                       try {
                           lock.wait();
                       } catch (InterruptedException e) {
                           throw new RuntimeException(e);
                       }
                   }
                   System.out.println("----------第"+i+"次---------");
                   System.out.println(Thread.currentThread().getName()+"生产超级兵");
                   name="超级兵移动线程";
                   lock.notifyAll();
               }
           }
        },"生产超级兵线程");
        Thread t2=new Thread(()->{
            for(int i=1;i<=5;i++){
                synchronized (lock) {
                    while(!name.equals(Thread.currentThread().getName())){
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    System.out.println(Thread.currentThread().getName()+"移动超级兵");
                    name="攻击防御塔线程";
                    lock.notifyAll();
                }
            }
        },"超级兵移动线程");

         Thread t3=new Thread(()->{
             for(int i=1;i<=5;i++){
                 synchronized (lock) {
                     while(!name.equals(Thread.currentThread().getName())){
                         try {
                             lock.wait();
                         } catch (InterruptedException e) {
                             throw new RuntimeException(e);
                         }
                     }
                     System.out.println(Thread.currentThread().getName()+"攻击防御塔");
                     name="生产超级兵线程";
                     lock.notifyAll();
                 }
             }
         },"攻击防御塔线程");
         t1.start();
        t2.start();
        t3.start();

    }

}
