package day27;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class TestTreadPool {
    public static void main(String[] args) {
        //核心线程数2个，最多3个，有一个救急线程
       //test1();
        test2();
    }
    public static void test1(){
        //拒绝策略默认是抛出异常
        ThreadPoolExecutor executor=new ThreadPoolExecutor(2,3,60, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(2),new ThreadPoolExecutor.DiscardOldestPolicy());
        executor.execute(()->{
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("任务1:"+Thread.currentThread().getName());

        });
        executor.execute(()->{
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("任务2:"+Thread.currentThread().getName());

        });
        executor.execute(()->{
            System.out.println("任务3:"+Thread.currentThread().getName());
        });
        executor.execute(()->{
            System.out.println("任务4:"+Thread.currentThread().getName());
        });
        executor.execute(()->{
            System.out.println("任务5:"+Thread.currentThread().getName());
        });
        executor.execute(()->{
            System.out.println("任务6:"+Thread.currentThread().getName());
        });
    }
    public static void test2(){
        Factory factory=new Factory();
        ThreadPoolExecutor executor=new ThreadPoolExecutor(2,3,60, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(2),factory);
        factory.setName("线程1");
        executor.execute(()->{
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName()+"正在执行");
        });
        factory.setName("线程2");
        executor.execute(()->{
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName()+"正在执行");
        });
        executor.execute(()->{
            System.out.println(Thread.currentThread().getName()+"正在执行");
        });
        executor.execute(()->{
            System.out.println(Thread.currentThread().getName()+"正在执行");
        });
        executor.execute(()->{
            System.out.println(Thread.currentThread().getName()+"正在执行");
        });

    }
}
class Factory implements ThreadFactory {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Thread newThread(Runnable r) {
        return new Thread(r,name);
    }
}